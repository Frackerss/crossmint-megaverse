package com.crossmint.megaverse.exception;

public class MegaverseApiClientException extends MegaverseException {
    public MegaverseApiClientException(String message) {
        super(message);
    }

    public MegaverseApiClientException(String message, Throwable cause) {
        super(message, cause);
    }
}
