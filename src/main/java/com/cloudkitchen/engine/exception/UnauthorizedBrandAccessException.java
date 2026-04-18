package com.cloudkitchen.engine.exception;

public class UnauthorizedBrandAccessException extends RuntimeException {
    public UnauthorizedBrandAccessException(String message) {
        super(message);
    }
}
