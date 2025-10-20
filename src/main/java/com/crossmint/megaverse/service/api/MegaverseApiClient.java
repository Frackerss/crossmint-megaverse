package com.crossmint.megaverse.service.api;

import com.crossmint.megaverse.exception.MegaverseApiClientException;

import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.time.Duration;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class MegaverseApiClient implements MegaverseApiClientInterface {

    private final HttpClient httpClient;
    private static final Duration TIMEOUT = Duration.ofSeconds(10);
    private static final int MAX_RETRIES = 5;
    private static final int WAIT_TIME_BACKOFF = 3;
    private static final Pattern CANDIDATE_ID_PATTERN = Pattern.compile("(\"candidateId\" *: *\")([^\"]+)(\")");


    //Redirects Cache: Src URL -> Dst URL
    private final Map<String, String> redirectCache = new ConcurrentHashMap<>();

    public MegaverseApiClient() {
        httpClient = HttpClient.newBuilder()
                .connectTimeout(TIMEOUT)
                .followRedirects(HttpClient.Redirect.NEVER) //Redirect manually handled for fun
                .build();
    }

    public String call(String method, String endpoint, String jsonBody) {
        return callWithRetries(method, endpoint, jsonBody, MAX_RETRIES);
    }

    private String callWithRetries(String method, String endpoint, String jsonBody, int retriesLeft) {
        if (retriesLeft == 0) {
            throw new MegaverseApiClientException("Max retries exceeded for request: " + method + " " + endpoint);
        }
        String redirectedEndpoint = redirectCache.getOrDefault(endpoint, endpoint);
        try {
            HttpRequest request = HttpRequest.newBuilder()
                    .uri(URI.create(redirectedEndpoint))
                    .header("Content-Type", "application/json")
                    .method(method.toUpperCase(), HttpRequest.BodyPublishers.ofString(jsonBody))
                    .timeout(TIMEOUT)
                    .build();

            String securedJsonBody = securedBody(jsonBody);
            System.out.println(">> " + method + " " + redirectedEndpoint + " Body: " +
                    (securedJsonBody.length() > 100 ? securedJsonBody.substring(0, 100) + "..." : securedJsonBody));

            HttpResponse<String> response = httpClient.send(request, HttpResponse.BodyHandlers.ofString());

            switch (response.statusCode()) {
                case 200, 201 -> {
                    System.out.println("<< HTTP OK: " + securedBody(response.body()));
                    return response.body();
                }
                case 308 -> { // Permanent Redirect
                    String newLocation = response.headers().firstValue("location")
                            .orElseThrow(() -> new MegaverseApiClientException(
                                    "HTTP 308 redirect response without Location header."));
                    //Insert original URL as key for multiples redirects
                    redirectCache.put(endpoint, newLocation);
                    System.out.println("-- HTTP 308 Redirect from: " + endpoint + " to: " + newLocation);
                    return callWithRetries(method, newLocation, jsonBody, retriesLeft - 1);
                }
                case 429 -> { // Too Many Requests
                    long waitTime = (long) Math.pow(WAIT_TIME_BACKOFF, MAX_RETRIES - retriesLeft) * 1000; // Exponential backoff
                    System.out.println("-- Rate limited. Retrying in " + waitTime + "ms...");
                    Thread.sleep(waitTime);
                    return callWithRetries(method, endpoint, jsonBody, retriesLeft - 1);
                }
                default -> throw new MegaverseApiClientException(
                        "HTTP Error: " + response.statusCode() + " - " + response.body());
            }
        } catch (java.net.ConnectException | java.net.http.HttpTimeoutException e) {
            System.out.println("-- Controlled exception. Retrying...");
            //Redirect cache clean in case of some error
            redirectCache.clear();
            return callWithRetries(method, endpoint, jsonBody, retriesLeft - 1);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            throw new MegaverseApiClientException("Request interrupted", e);
        } catch (Exception e) {
            throw new MegaverseApiClientException("An unexpected error occurred during API call", e);
        }
    }

    private String securedBody(String originalBody) {
        Matcher matcher = CANDIDATE_ID_PATTERN.matcher(originalBody);
        if (matcher.find()) {
            StringBuilder sb = new StringBuilder();
            matcher.appendReplacement(sb, matcher.group(1) + matcher.group(2).substring(0, Math.min(matcher.group(2).length(), 8)) + "..." + matcher.group(3));
            matcher.appendTail(sb);
            return sb.toString();
        }
        return originalBody;
    }
}
