package com.crossmint.megaverse.service.api;

import java.util.concurrent.CompletableFuture;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.TimeUnit;
import java.util.stream.Stream;

public class MegaverseAsyncDecoratorApiClient implements MegaverseApiClientInterface {

    private final MegaverseApiClientInterface decoratedClient;
    private final ExecutorService executorService;
    private final static int MAX_CONCURRENT_REQUESTS = Math.max(5, Runtime.getRuntime().availableProcessors() - 1);
    private final static int TIMEOUT = 10; //Big for hard galaxy resets


    public MegaverseAsyncDecoratorApiClient(MegaverseApiClientInterface decoratedClient) {
        this.decoratedClient = decoratedClient;
        this.executorService = Executors.newFixedThreadPool(MAX_CONCURRENT_REQUESTS);
    }

    @Override
    public String call(String method, String endpoint, String jsonBody) {
        executorService.submit(() -> decoratedClient.call(method, endpoint, jsonBody));
        return "";
    }

    public void shutdown() {
        executorService.shutdown();
        try {
            if (!executorService.awaitTermination(TIMEOUT, TimeUnit.MINUTES)) {
                executorService.shutdownNow();
            }
        } catch (InterruptedException e) {
            executorService.shutdownNow();
            Thread.currentThread().interrupt();
        }
    }
}