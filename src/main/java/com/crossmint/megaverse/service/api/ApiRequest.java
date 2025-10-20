package com.crossmint.megaverse.service.api;

public record ApiRequest(String method, String endpoint, String jsonBody) {
}
