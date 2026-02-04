package com.slotexercise.slotexercise.application.usecase;

import com.slotexercise.slotexercise.domain.model.Reserve;

public interface CreateReserveUseCase {

    Reserve createReserve(Long userId, Long slotId);
}
