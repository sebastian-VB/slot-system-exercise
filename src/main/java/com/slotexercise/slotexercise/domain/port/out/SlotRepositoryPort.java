package com.slotexercise.slotexercise.domain.port.out;

import com.slotexercise.slotexercise.domain.model.Slot;
import com.slotexercise.slotexercise.domain.model.SlotState;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

public interface SlotRepositoryPort {

    Optional<Slot> findById(Long id);
    List<Slot> findAllSlots();
    List<Slot> findBySlotState(SlotState state);
    Slot save(Slot slot);
    void delete(Long id);
}
