package com.slotexercise.slotexercise.application.usecase;

import com.slotexercise.slotexercise.domain.model.Reserve;

import java.util.List;
import java.util.Map;

public interface GetReserveUseCase {

    Reserve getReserveById(Long id);
    Map<String, Object> getReserveDetails(Long id);
    List<Reserve> getReserves();
    List<Reserve> getReserveByUserId(Long userId);
    List<Reserve> getActiveReserves();
}
