package com.slotexercise.slotexercise.domain.port.out;

import com.slotexercise.slotexercise.domain.model.Reserve;
import com.slotexercise.slotexercise.domain.model.ReserveState;

import java.util.List;
import java.util.Optional;

public interface ReserveRepositoryPort {

    Reserve save(Reserve reserve);
    Optional<Reserve> findById(Long id);
    Optional<Reserve> findActiveReserveBySlotId(Long id);
    List<Reserve> listReserve();
    List<Reserve> findByUserId(Long userId);
    List<Reserve> findByState(ReserveState state);
    void deleteById(Long id);
}
