package com.slotexercise.slotexercise.domain.exception;

public class ReserveAlreadyCancelledException extends RuntimeException{

    public ReserveAlreadyCancelledException(String message) {
        super(message);
    }
}
