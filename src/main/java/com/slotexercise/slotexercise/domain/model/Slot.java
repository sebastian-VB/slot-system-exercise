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
        this.dateHour = dateHour;
        this.state = state;
    }

    /**
     * Factory method para CREAR un nuevo Slot (CON validaciones)
     * Usado por SlotRestMapper al recibir un SlotRequestDTO
     */
    public static Slot create(LocalDateTime dateHour){
        verifyDate(dateHour);
        return new Slot(null, dateHour, SlotState.DISPONIBLE);
    }

    /**
     * Factory method para RECONSTRUIR un Slot existente (SIN validaciones)
     * Usado por SlotPersistenceMapper al leer desde la base de datos
     */
    public static Slot reconstruct(Long id, LocalDateTime dateHour, SlotState state) {
        return new Slot(id, dateHour, state);
    }

    // Validar fecha
    public static void verifyDate(LocalDateTime time){
        if(time.isBefore(LocalDateTime.now())){
            throw new SlotInvalidException("No se puede crear un slot con fecha pasada");
        }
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
