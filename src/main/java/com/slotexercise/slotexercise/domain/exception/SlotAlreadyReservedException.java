package com.slotexercise.slotexercise.domain.exception;

public class SlotAlreadyReservedException extends RuntimeException{

    public SlotAlreadyReservedException (String message) {
        super(message);
    }
}
