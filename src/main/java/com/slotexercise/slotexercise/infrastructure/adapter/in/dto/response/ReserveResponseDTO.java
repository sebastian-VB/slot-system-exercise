package com.slotexercise.slotexercise.infrastructure.adapter.in.dto.response;

import com.slotexercise.slotexercise.domain.model.ReserveState;

import java.time.LocalDateTime;

public record ReserveResponseDTO(

        Long id,
        LocalDateTime dateCreation,
        ReserveState state,

        Long user_id,
        Long slot_id
) {
}
