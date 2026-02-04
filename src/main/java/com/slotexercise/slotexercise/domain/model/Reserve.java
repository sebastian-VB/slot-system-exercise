package com.slotexercise.slotexercise.domain.model;

import com.slotexercise.slotexercise.domain.exception.ReserveAlreadyCancelledException;

import java.time.LocalDateTime;

public class Reserve {

    private final Long id;
    private final Long userId;
    private final Long slotId;
    private final LocalDateTime dateCreation;
    private ReserveState state;

    public Reserve(Long id, Long userId, Long slotId, LocalDateTime dateCreation, ReserveState state) {
        this.id = id;
        this.userId = userId;
        this.slotId = slotId;
        this.dateCreation = dateCreation;
        this.state = state;
    }

    /**
     * Factory method para CREAR una nueva reserva (CON validaciones)
     */
    public static Reserve create(Long userId, Long slotId) {
        validateIds(userId, slotId);

        return new Reserve(
                null,
                userId,
                slotId,
                LocalDateTime.now(),
                ReserveState.ACTIVA
        );
    }

    /**
     * Factory method para RECONSTRUIR desde BD (SIN validaciones)
     */
    public static Reserve reconstruct(Long id, Long usuarioId, Long slotId,
                                      LocalDateTime fechaCreacion, ReserveState state) {
        return new Reserve(id, usuarioId, slotId, fechaCreacion, state);
    }

    /**
     * REGLA DE NEGOCIO: Cancelar una reserva
     * - Solo se puede cancelar si está ACTIVA
     * - Al cancelar, el slot asociado debe liberarse (responsabilidad del servicio)
     */
    public void cancel() {
        if (state == ReserveState.CANCELADA) {
            throw new ReserveAlreadyCancelledException(
                    "La reserva ya está cancelada"
            );
        }
        this.state = ReserveState.CANCELADA;
    }

    /**
     * Verifica si la reserva está activa
     */
    public boolean isActive() {
        return state == ReserveState.ACTIVA;
    }

    /**
     * Validación de IDs
     */
    private static void validateIds(Long userId, Long slotId) {
        if (userId == null || userId <= 0) {
            throw new IllegalArgumentException("El ID del usuario es inválido");
        }
        if (slotId == null || slotId <= 0) {
            throw new IllegalArgumentException("El ID del slot es inválido");
        }
    }

    public Long getId() {
        return id;
    }

    public Long getUserId() {
        return userId;
    }

    public Long getSlotId() {
        return slotId;
    }

    public LocalDateTime getDateCreation() {
        return dateCreation;
    }

    public ReserveState getState() {
        return state;
    }
}
