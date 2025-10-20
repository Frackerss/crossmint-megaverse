package com.crossmint.megaverse.service.api;

public interface MegaverseApiClientInterface {
    String call(String method, String endpoint, String jsonBody);
}
