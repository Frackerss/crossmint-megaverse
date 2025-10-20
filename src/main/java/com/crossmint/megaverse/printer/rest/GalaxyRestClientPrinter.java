package com.crossmint.megaverse.printer.rest;

import com.crossmint.megaverse.model.AstralObject;
import com.crossmint.megaverse.model.Galaxy;
import com.crossmint.megaverse.model.GalaxyCoordinate;
import com.crossmint.megaverse.model.POLYanet;
import com.crossmint.megaverse.printer.GalaxyPrinter;

import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.time.Duration;

public class GalaxyRestClientPrinter implements GalaxyPrinter {

    private static final String BASE_URL = "https://challenge.crossmint.io/api";
    private final String candidateId;
    private final HttpClient httpClient;
    private static final Duration TIMEOUT = Duration.ofSeconds(10);
    private static final int MAX_RETRIES = 5;

    public GalaxyRestClientPrinter() {
        this.httpClient = HttpClient.newBuilder()
                .connectTimeout(TIMEOUT)
                .build();
        this.candidateId = System.getenv("CANDIDATE_ID");
        if (this.candidateId == null || this.candidateId.isBlank()) {
            System.err.println("Error: CANDIDATE_ID environment variable not set.");
            System.exit(1);
        }
    }

    public void generate(AstralObject object) {
        call("POST", object, BASE_URL + "/" + object.endpoint(), MAX_RETRIES);
    }

    public void call(String method, AstralObject object, String endpoint, int ttl) {
        if(ttl == 0) {
            System.err.println("Max redirects exceeded.");
            System.exit(1);
        }
        try {

            String jsonBody = "{\"row\": " + object.getGalaxyCoordinate().row()
                    + ", \"column\": " + object.getGalaxyCoordinate().column() + ", \"candidateId\": \"" + candidateId + "\"}";

            HttpRequest request = HttpRequest.newBuilder()
                    .uri(URI.create(endpoint))
                    .header("Content-Type", "application/json")
                    .method(method, HttpRequest.BodyPublishers.ofString(jsonBody))
                    .timeout(TIMEOUT)
                    .build();

            System.out.println(">> " + method + " " + object.endpoint() + " at " + object.getGalaxyCoordinate());

            HttpResponse<String> response = httpClient.send(request, HttpResponse.BodyHandlers.ofString());

            switch (response.statusCode()) {
                case 200 -> System.out.println("<< HTTP OK: " + response.body());
                case 308 ->  call(method, object, response.headers().map().get("location").get(0), ttl - 1);
                case 429 ->  {
                    long waitTime = (long) Math.pow(2, MAX_RETRIES - ttl) * 1000; // Exponential backoff
                    System.out.println("-- Next retry in (ms): " + waitTime);
                    try {
                        Thread.sleep(waitTime);
                    } catch (InterruptedException ie) {
                        Thread.currentThread().interrupt();
                        System.exit(1);
                    }
                    call(method, object, endpoint, ttl - 1);
                }
                default -> {
                    System.out.println("<< HTTP " + response.statusCode() + ": " + response.body());
                    System.exit(1);
                }
            }
        } catch (Exception e) {
            System.err.println(e.getMessage());
            System.exit(1);
        }
    }

    public void delete(AstralObject object) {
        call("DELETE", object, BASE_URL + "/" + object.endpoint(), MAX_RETRIES);
    }


    @Override
    public void print(Galaxy galaxy) {
        galaxy.getAstralObjects().forEach(this::generate);
    }

    @Override
    public void reset(Galaxy galaxy) {
        int finalRow = galaxy.getEndOfSpace().row();
        int finalColumn = galaxy.getEndOfSpace().column();

        for (int row = 0; row <= finalRow; row++) {
            for (int column = 0; column <= finalColumn; column++) {
                delete(new POLYanet(new GalaxyCoordinate(row, column)));
            }
        }
    }

}
