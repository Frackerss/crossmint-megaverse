package com.crossmint.megaverse.exception;

public class MegaverseException extends RuntimeException {
    public MegaverseException(String message) {
        super(message);
    }

    public MegaverseException(String message, Throwable cause) {
        super(message, cause);
    }
}
