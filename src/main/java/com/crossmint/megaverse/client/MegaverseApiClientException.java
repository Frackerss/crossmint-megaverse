package com.crossmint.megaverse.client;

public class MegaverseApiClientException extends MegaverseException {
    public MegaverseApiClientException(String message) {
        super(message);
    }

    public MegaverseApiClientException(String message, Throwable cause) {
        super(message, cause);
    }
}
