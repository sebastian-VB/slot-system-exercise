package com.slotexercise.slotexercise.infrastructure.adapter.in.dto.response;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.slotexercise.slotexercise.domain.model.SlotState;

import java.time.LocalDateTime;

public record SlotResponseDTO(

    Long id,

    @JsonFormat(pattern = "yyyy-MM-dd'T'HH:mm:ss")
    LocalDateTime dateHour,

    SlotState state
){}
