package com.slotexercise.slotexercise.domain.port.out;

import com.slotexercise.slotexercise.domain.model.Slot;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

public interface SlotRepositoryPort {

    Optional<Slot> findById(Long id);
    List<Slot> findAvialableFrom(LocalDateTime dateFrom);
    Slot save(Slot slot);
}
