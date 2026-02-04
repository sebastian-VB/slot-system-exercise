package com.slotexercise.slotexercise.infrastructure.adapter.in.controller;

import com.slotexercise.slotexercise.application.usecase.CreateSlotUseCase;
import com.slotexercise.slotexercise.application.usecase.DeleteSlotUseCase;
import com.slotexercise.slotexercise.application.usecase.ListSlotsUseCase;
import com.slotexercise.slotexercise.domain.model.Slot;
import com.slotexercise.slotexercise.domain.model.SlotState;
import com.slotexercise.slotexercise.infrastructure.adapter.in.dto.request.SlotRequestDTO;
import com.slotexercise.slotexercise.infrastructure.adapter.in.dto.response.SlotResponseDTO;
import com.slotexercise.slotexercise.infrastructure.adapter.in.mapper.SlotRestMapper;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/slot")
public class SlotController {

    private final CreateSlotUseCase createSlotUseCase;
    private final ListSlotsUseCase listSlotsUseCase;
    private final DeleteSlotUseCase deleteSlotUseCase;

    private final SlotRestMapper slotRestMapper;

    public SlotController(
            CreateSlotUseCase createSlotUseCase,
            ListSlotsUseCase listSlotsUseCase,
            DeleteSlotUseCase deleteSlotUseCase,
            SlotRestMapper slotRestMapper
    ) {
        this.createSlotUseCase = createSlotUseCase;
        this.listSlotsUseCase = listSlotsUseCase;
        this.deleteSlotUseCase = deleteSlotUseCase;
        this.slotRestMapper = slotRestMapper;
    }

    @PostMapping
    public ResponseEntity<SlotResponseDTO> create(@Valid @RequestBody SlotRequestDTO slotRequestDTO){

        Slot slot = createSlotUseCase.createSlot(slotRestMapper.toDomain(slotRequestDTO));
        return ResponseEntity.ok().body(slotRestMapper.toResponse(slot));
    }

    @GetMapping
    public ResponseEntity<List<SlotResponseDTO>> listSlots(){

        List<Slot> slots = listSlotsUseCase.listSlots();
        return ResponseEntity.ok().body(slotRestMapper.toResponseList(slots));
    }

    @GetMapping("/{state}")
    public ResponseEntity<List<SlotResponseDTO>> listSlotsByState(@PathVariable SlotState state){

        List<Slot> slots = listSlotsUseCase.listSlotWithState(state);
        return ResponseEntity.ok().body(slotRestMapper.toResponseList(slots));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteSlot(@PathVariable Long id) {
        deleteSlotUseCase.deleteSlot(id);
        return ResponseEntity.noContent().build();
    }
}
