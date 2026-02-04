package com.slotexercise.slotexercise.application.service;

import com.slotexercise.slotexercise.application.usecase.CancelReserveUseCase;
import com.slotexercise.slotexercise.application.usecase.CreateReserveUseCase;
import com.slotexercise.slotexercise.application.usecase.GetReserveUseCase;
import com.slotexercise.slotexercise.domain.exception.ReserveNotFoundException;
import com.slotexercise.slotexercise.domain.exception.SlotAlreadyReservedException;
import com.slotexercise.slotexercise.domain.exception.SlotNotFoundException;
import com.slotexercise.slotexercise.domain.exception.UserNotFoundException;
import com.slotexercise.slotexercise.domain.model.Reserve;
import com.slotexercise.slotexercise.domain.model.ReserveState;
import com.slotexercise.slotexercise.domain.model.Slot;
import com.slotexercise.slotexercise.domain.model.User;
import com.slotexercise.slotexercise.domain.port.out.ReserveRepositoryPort;
import com.slotexercise.slotexercise.domain.port.out.SlotRepositoryPort;
import com.slotexercise.slotexercise.domain.port.out.UserRepositoryPort;

import java.util.List;
import java.util.Map;

public class ReserveService implements CreateReserveUseCase, CancelReserveUseCase, GetReserveUseCase {

    private final ReserveRepositoryPort reserveRepositoryPort;
    private final UserRepositoryPort userRepositoryPort;
    private final SlotRepositoryPort slotRepositoryPort;

    public ReserveService(
            ReserveRepositoryPort reserveRepositoryPort,
            UserRepositoryPort userRepositoryPort,
            SlotRepositoryPort slotRepositoryPort
    ) {
        this.reserveRepositoryPort = reserveRepositoryPort;
        this.userRepositoryPort = userRepositoryPort;
        this.slotRepositoryPort = slotRepositoryPort;
    }

    /**
     * Cancelar una reserva
     * REGLAS DE NEGOCIO:
     * 1. La reserva debe existir
     * 2. La reserva debe estar ACTIVA
     * 3. Al cancelar, el slot se libera (cambia a DISPONIBLE)
     */
    @Override
    public Reserve cancelReserve(Long reserveId) {

        Reserve reserve = reserveRepositoryPort.findById(reserveId)
                .orElseThrow(()-> new ReserveNotFoundException(
                        "Reserva no encontrada con id: " + reserveId
                ));

        reserve.cancel();

        Slot slot = slotRepositoryPort.findById(reserve.getSlotId())
                .orElseThrow(()-> new SlotNotFoundException(
                        "Slot no encontrado con el id: " + reserve.getSlotId()
                ));

        slot.release();
        slotRepositoryPort.save(slot);

        return reserveRepositoryPort.save(reserve);
    }

    /**
     * Crear una reserva
     * REGLAS DE NEGOCIO:
     * 1. El usuario debe existir
     * 2. El slot debe existir
     * 3. El slot debe estar DISPONIBLE
     * 4. No puede haber una reserva activa para ese slot
     * 5. El slot se marca como RESERVADO
     */
    @Override
    public Reserve createReserve(Long userId, Long slotId) {

        User user = userRepositoryPort.findById(userId)
                .orElseThrow(()-> new UserNotFoundException(
                        "Usuario no encontrado con id: " + userId
                ));

        Slot slot = slotRepositoryPort.findById(slotId)
                .orElseThrow(()-> new SlotNotFoundException(
                        "Slot no encontrado con el id: " + slotId
                ));

        reserveRepositoryPort.findActiveReserveBySlotId(slotId)
                .ifPresent(existingReserve->{
                    throw new SlotAlreadyReservedException("El slot ya tiene reserva");
                });

        slot.reserve();
        slotRepositoryPort.save(slot);

        Reserve reserve = Reserve.create(userId, slotId);

        return reserveRepositoryPort.save(reserve);
    }

    @Override
    public Reserve getReserveById(Long id) {
        return reserveRepositoryPort.findById(id)
                .orElseThrow(()-> new ReserveNotFoundException(
                        "No existe reserva con ese id: " + id
                ));
    }

    @Override
    public Map<String, Object> getReserveDetails(Long id) {

        Reserve reserve = reserveRepositoryPort.findById(id)
                .orElseThrow(()-> new ReserveNotFoundException(
                        "Reserva no encontrada con id: " + id
                ));

        User user = userRepositoryPort.findById(reserve.getUserId())
                .orElseThrow(()-> new UserNotFoundException(
                        "Usuario no encontrado con id: " + reserve.getUserId()
                ));

        Slot slot = slotRepositoryPort.findById(reserve.getSlotId())
                .orElseThrow(()-> new SlotNotFoundException(
                        "Slot no encontrado con el id: " + reserve.getSlotId()
                ));

        return Map.of(
                "reserve", reserve,
                "user", user,
                "slot", slot
        );
    }

    @Override
    public List<Reserve> getReserves() {
        return reserveRepositoryPort.listReserve();
    }

    @Override
    public List<Reserve> getReserveByUserId(Long userId) {
        return reserveRepositoryPort.findByUserId(userId);
    }

    @Override
    public List<Reserve> getActiveReserves() {
        return reserveRepositoryPort.findByState(ReserveState.ACTIVA);
    }

}
