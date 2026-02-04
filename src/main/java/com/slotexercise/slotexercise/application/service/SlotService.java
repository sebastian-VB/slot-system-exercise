package com.slotexercise.slotexercise.application.service;

import com.slotexercise.slotexercise.application.usecase.CreateSlotUseCase;
import com.slotexercise.slotexercise.application.usecase.DeleteSlotUseCase;
import com.slotexercise.slotexercise.application.usecase.ListSlotsUseCase;
import com.slotexercise.slotexercise.domain.exception.SlotCannotBeDeletedException;
import com.slotexercise.slotexercise.domain.exception.SlotNotFoundException;
import com.slotexercise.slotexercise.domain.model.Slot;
import com.slotexercise.slotexercise.domain.model.SlotState;
import com.slotexercise.slotexercise.domain.port.out.SlotRepositoryPort;

import java.util.List;

public class SlotService implements CreateSlotUseCase, ListSlotsUseCase, DeleteSlotUseCase {

    private final SlotRepositoryPort slotRepositoryPort;

    public SlotService(SlotRepositoryPort slotRepository) {
        this.slotRepositoryPort = slotRepository;
    }

    @Override
    public Slot createSlot(Slot slot) {
        return slotRepositoryPort.save(slot);
    }

    @Override
    public List<Slot> listSlots() {
        return slotRepositoryPort.findAllSlots();
    }

    @Override
    public List<Slot> listSlotWithState(SlotState state) {
        return slotRepositoryPort.findBySlotState(state);
    }

    @Override
    public void deleteSlot(Long id) {

        Slot slot = slotRepositoryPort.findById(id)
                .orElseThrow(() -> new SlotNotFoundException(
                        "No se encontró el slot con id: " + id
                ));

        validateCanBeDeleted(slot);
        slotRepositoryPort.delete(id);
    }

    /**
     * Regla de negocio: Solo se pueden eliminar slots DISPONIBLES
     */
    private void validateCanBeDeleted(Slot slot) {
        if (slot.getState() == SlotState.RESERVADO) {
            throw new SlotCannotBeDeletedException(
                    "No se puede eliminar un slot que está reservado"
            );
        }
    }
}
