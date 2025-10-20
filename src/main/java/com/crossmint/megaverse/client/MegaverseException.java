package com.crossmint.megaverse.client;

public class MegaverseException extends RuntimeException {
    public MegaverseException(String message) {
        super(message);
    }

    public MegaverseException(String message, Throwable cause) {
        super(message, cause);
    }
}
