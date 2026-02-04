package com.slotexercise.slotexercise.domain.exception;

public class SlotCannotBeDeletedException extends RuntimeException{

    public SlotCannotBeDeletedException(String message) {
        super(message);
    }
}
