package com.slotexercise.slotexercise.infrastructure.adapter.in.dto.request;

import jakarta.validation.constraints.NotNull;

public record ReserveRequestDTO(

        @NotNull(message = "El ID del usuario es obligatorio")
        Long user_id,

        @NotNull(message = "El ID del slot es obligatorio")
        Long slot_id
) {
}
