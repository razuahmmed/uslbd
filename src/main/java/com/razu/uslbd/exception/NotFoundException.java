package com.razu.uslbd.exception;

/**
 * @author razu ahmmed
 */

public class NotFoundException extends RuntimeException {

    private final String message;

    public NotFoundException(String message) {
        super();
        this.message = message;
    }

    @Override
    public String getMessage() {
        return message;
    }
}