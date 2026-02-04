package com.slotexercise.slotexercise.domain.exception;

public class ReserveNotFoundException extends RuntimeException{

    public ReserveNotFoundException(String message) {
        super(message);
    }
}
