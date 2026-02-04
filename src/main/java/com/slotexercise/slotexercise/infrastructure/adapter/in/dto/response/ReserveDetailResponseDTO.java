package com.slotexercise.slotexercise.infrastructure.adapter.in.dto.response;

import com.slotexercise.slotexercise.domain.model.ReserveState;

import java.time.LocalDateTime;

public record ReserveDetailResponseDTO(

        Long id,
        LocalDateTime dateCreation,
        ReserveState state,

        UserResponseDTO user,
        SlotResponseDTO slot
) {
}
