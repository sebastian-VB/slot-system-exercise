package com.slotexercise.slotexercise.application.service;

import com.slotexercise.slotexercise.application.usecase.CreateSlotUseCase;
import com.slotexercise.slotexercise.domain.model.Slot;
import com.slotexercise.slotexercise.domain.port.out.SlotRepositoryPort;

public class SlotService implements CreateSlotUseCase {

    private final SlotRepositoryPort slotRepositoryPort;

    public SlotService(SlotRepositoryPort slotRepository) {
        this.slotRepositoryPort = slotRepository;
    }

    @Override
    public Slot createSlot(Slot slot) {
        return slotRepositoryPort.save(slot);
    }
}
