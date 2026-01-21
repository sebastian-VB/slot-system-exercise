package com.slotexercise.slotexercise.infrastructure.adapter.in.controller;

import com.slotexercise.slotexercise.application.usecase.CreateSlotUseCase;
import com.slotexercise.slotexercise.domain.model.Slot;
import com.slotexercise.slotexercise.infrastructure.adapter.in.dto.request.SlotRequestDTO;
import com.slotexercise.slotexercise.infrastructure.adapter.in.dto.response.SlotResponseDTO;
import com.slotexercise.slotexercise.infrastructure.adapter.in.mapper.SlotRestMapper;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/v1/slot")
public class SlotController {

    private final CreateSlotUseCase createSlotUseCase;

    private final SlotRestMapper slotRestMapper;

    public SlotController(CreateSlotUseCase createSlotUseCase, SlotRestMapper slotRestMapper) {
        this.createSlotUseCase = createSlotUseCase;
        this.slotRestMapper = slotRestMapper;
    }

    @PostMapping
    public SlotResponseDTO create(@Valid @RequestBody SlotRequestDTO slotRequestDTO){

        Slot slot = createSlotUseCase.createSlot(slotRestMapper.toDomain(slotRequestDTO));

        return slotRestMapper.toResponse(slot);
    }
}
