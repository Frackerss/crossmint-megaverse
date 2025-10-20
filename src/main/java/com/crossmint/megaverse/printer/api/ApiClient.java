package com.crossmint.megaverse.printer.api;

import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.time.Duration;

public class ApiClient {

    private final HttpClient httpClient;
    private static final Duration TIMEOUT = Duration.ofSeconds(10);
    private static final int MAX_RETRIES = 5;

    public ApiClient() {
        this.httpClient = HttpClient.newBuilder()
                .connectTimeout(TIMEOUT)
                .build();
    }

    public void call(String method, String endpoint, String jsonBody) {
        callWithRetries(method, endpoint, jsonBody, MAX_RETRIES);
    }

    private void callWithRetries(String method, String endpoint, String jsonBody, int retriesLeft) {
        if (retriesLeft == 0) {
            System.err.println("Max retries exceeded for endpoint: " + endpoint);
            // In a real-world scenario, you might throw a custom exception here
            System.exit(1);
        }

        try {
            HttpRequest request = HttpRequest.newBuilder()
                    .uri(URI.create(endpoint))
                    .header("Content-Type", "application/json")
                    .method(method.toUpperCase(), HttpRequest.BodyPublishers.ofString(jsonBody))
                    .timeout(TIMEOUT)
                    .build();

            System.out.println(">> " + method + " " + endpoint);

            HttpResponse<String> response = httpClient.send(request, HttpResponse.BodyHandlers.ofString());

            switch (response.statusCode()) {
                case 200: // OK
                    System.out.println("<< HTTP OK: " + response.body());
                    break;
                case 308: // Permanent Redirect
                    String newEndpoint = response.headers().map().get("location").get(0);
                    System.out.println("-- Redirecting to: " + newEndpoint);
                    callWithRetries(method, newEndpoint, jsonBody, retriesLeft - 1);
                    break;
                case 429: // Too Many Requests
                    long waitTime = (long) Math.pow(2, MAX_RETRIES - retriesLeft) * 1000; // Exponential backoff
                    System.out.println("-- Rate limited. Retrying in " + waitTime + "ms...");
                    Thread.sleep(waitTime);
                    callWithRetries(method, endpoint, jsonBody, retriesLeft - 1);
                    break;
                default:
                    System.err.println("<< HTTP Error " + response.statusCode() + ": " + response.body());
                    // Again, a custom exception would be better here
                    System.exit(1);
            }
        } catch (Exception e) {
            System.err.println("An unexpected error occurred: " + e.getMessage());
            if (e instanceof InterruptedException) {
                Thread.currentThread().interrupt();
            }
            System.exit(1);
        }
    }
}
