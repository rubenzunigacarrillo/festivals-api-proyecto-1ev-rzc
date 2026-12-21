package com.joyfe.festivals.exception;

public abstract class FestivalException extends RuntimeException {
    protected FestivalException(String message) {
        super(message);
    }
}
