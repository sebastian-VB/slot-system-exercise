package com.slotexercise.slotexercise.application.usecase;

import com.slotexercise.slotexercise.domain.model.Reserve;

public interface CancelReserveUseCase {

    Reserve cancelReserve(Long reserveId);
}
