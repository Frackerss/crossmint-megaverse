package com.crossmint.megaverse.service.api;

import com.crossmint.megaverse.exception.MegaverseApiClientException;

import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.time.Duration;

public class MegaverseApiClient {

    private final HttpClient httpClient;
    private static final Duration TIMEOUT = Duration.ofSeconds(10);
    private static final int MAX_RETRIES = 5;


    public MegaverseApiClient() {
        httpClient = HttpClient.newBuilder()
                .connectTimeout(TIMEOUT)
                .build();
    }

    public String call(String method, String endpoint, String jsonBody) {
        return callWithRetries(method, endpoint, jsonBody, MAX_RETRIES);
    }

    private String callWithRetries(String method, String endpoint, String jsonBody, int retriesLeft) {
        if (retriesLeft == 0) {
            throw new MegaverseApiClientException("Max retries exceeded for request: " + method + " " + endpoint);
        }
        try {
            HttpRequest request = HttpRequest.newBuilder()
                    .uri(URI.create(endpoint))
                    .header("Content-Type", "application/json")
                    .method(method.toUpperCase(), HttpRequest.BodyPublishers.ofString(jsonBody))
                    .timeout(TIMEOUT)
                    .build();

            System.out.println(">> " + method + " " + endpoint + " " + jsonBody);

            HttpResponse<String> response = httpClient.send(request, HttpResponse.BodyHandlers.ofString());

            switch (response.statusCode()) {
                case 200, 201 -> {
                    System.out.println("<< HTTP OK: " + response.body());
                    return response.body();
                }
                case 308 -> { // Permanent Redirect
                    String newLocation = response.headers().firstValue("location")
                            .orElseThrow(() -> new MegaverseApiClientException(
                                    "HTTP 308 redirect response without Location header."));
                    System.out.println("-- Redirecting to: " + newLocation);
                    return callWithRetries(method, newLocation, jsonBody, retriesLeft - 1);
                }
                case 429 -> { // Too Many Requests
                    long waitTime = (long) Math.pow(2, MAX_RETRIES - retriesLeft) * 1000; // Exponential backoff
                    System.out.println("-- Rate limited. Retrying in " + waitTime + "ms...");
                    Thread.sleep(waitTime);
                    return callWithRetries(method, endpoint, jsonBody, retriesLeft - 1);
                }
                default -> throw new MegaverseApiClientException(
                        "HTTP Error: " + response.statusCode() + " - " + response.body());
            }
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            throw new MegaverseApiClientException("Request interrupted", e);
        } catch (Exception e) {
            throw new MegaverseApiClientException("An unexpected error occurred during API call", e);
        }
    }
}
