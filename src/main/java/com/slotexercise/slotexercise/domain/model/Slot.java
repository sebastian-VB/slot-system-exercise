package com.slotexercise.slotexercise.domain.model;

import com.slotexercise.slotexercise.domain.exception.SlotInvalidException;
import com.slotexercise.slotexercise.domain.exception.SlotNotUnavailableException;

import java.time.LocalDateTime;

public class Slot {

    private final Long id;
    private final LocalDateTime dateHour;
    private SlotState state;

    public Slot(Long id, LocalDateTime dateHour, SlotState state) {
        this.id = id;
        this.dateHour = verifyDate(dateHour); //no aceptar fechas pasadas
        this.state = state;
    }

    //REGLA: no se puede reservar un slot padaso
    public void reserve(){
        if(dateHour.isBefore(LocalDateTime.now())){
            throw new SlotInvalidException("No se puede reservar un slot pasado");
        }

        if(state == SlotState.RESERVADO){
            throw new SlotNotUnavailableException("Slot ya reservado");
        }

        this.state = SlotState.RESERVADO;
    }

    //REGLA: liberar al slot al cancelar la reserva
    public void release(){
        this.state = SlotState.DISPONIBLE;
    }

    public LocalDateTime verifyDate(LocalDateTime time){

        if(time.isBefore(LocalDateTime.now())){
            throw new SlotInvalidException("No se puede crear un slot con fecha pasada");
        }

        return time;
    }

    public Long getId() {
        return id;
    }

    public LocalDateTime getDateHour() {
        return dateHour;
    }

    public SlotState getState() {
        return state;
    }
}
