package com.slotexercise.slotexercise.infrastructure.adapter.in.controller;

import com.slotexercise.slotexercise.application.usecase.CancelReserveUseCase;
import com.slotexercise.slotexercise.application.usecase.CreateReserveUseCase;
import com.slotexercise.slotexercise.application.usecase.GetReserveUseCase;
import com.slotexercise.slotexercise.domain.model.Reserve;
import com.slotexercise.slotexercise.domain.model.Slot;
import com.slotexercise.slotexercise.domain.model.User;
import com.slotexercise.slotexercise.infrastructure.adapter.in.dto.request.ReserveRequestDTO;
import com.slotexercise.slotexercise.infrastructure.adapter.in.dto.response.ReserveDetailResponseDTO;
import com.slotexercise.slotexercise.infrastructure.adapter.in.dto.response.ReserveResponseDTO;
import com.slotexercise.slotexercise.infrastructure.adapter.in.mapper.ReserveRestMapper;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/v1/reserve")
public class ReserveController {

    private final CreateReserveUseCase createReserveUseCase;
    private final CancelReserveUseCase cancelReserveUseCase;
    private final GetReserveUseCase getReserveUseCase;

    private final ReserveRestMapper reserveRestMapper;

    public ReserveController(
            CreateReserveUseCase createReserveUseCase,
            CancelReserveUseCase cancelReserveUseCase,
            GetReserveUseCase getReserveUseCase,
            ReserveRestMapper reserveRestMapper
    ) {
        this.createReserveUseCase = createReserveUseCase;
        this.cancelReserveUseCase = cancelReserveUseCase;
        this.getReserveUseCase = getReserveUseCase;
        this.reserveRestMapper = reserveRestMapper;
    }

    @PostMapping
    public ResponseEntity<ReserveResponseDTO> create(@Valid @RequestBody ReserveRequestDTO reserveRequestDTO){

        Reserve reserve = createReserveUseCase.createReserve(
                reserveRequestDTO.user_id(), reserveRequestDTO.slot_id()
        );
        return ResponseEntity.ok().body(reserveRestMapper.toResponse(reserve));
    }

    @PatchMapping("/{id}")
    public ResponseEntity<ReserveResponseDTO> cancelReserve(@PathVariable Long id){

        Reserve reserve = cancelReserveUseCase.cancelReserve(id);
        return ResponseEntity.ok().body(reserveRestMapper.toResponse(reserve));
    }

    @GetMapping
    public ResponseEntity<List<ReserveResponseDTO>> listReserve(){

        return ResponseEntity.ok().body(
                reserveRestMapper.toResponseList(getReserveUseCase.getReserves())
        );
    }

    @GetMapping("/{id}")
    public ResponseEntity<ReserveResponseDTO> getReserve(@PathVariable Long id){

        Reserve reserve = getReserveUseCase.getReserveById(id);
        return ResponseEntity.ok().body(reserveRestMapper.toResponse(reserve));
    }

    @GetMapping("/{id}/detail")
    public ResponseEntity<ReserveDetailResponseDTO> getReserveDetail(@PathVariable Long id){

        Map<String, Object> reserveDetail = getReserveUseCase.getReserveDetails(id);
        ReserveDetailResponseDTO reserveDetailResponseDTO = reserveRestMapper.toResponseDetail(
                (Reserve) reserveDetail.get("reserve"),
                (User) reserveDetail.get("user"),
                (Slot) reserveDetail.get("slot")
        );

        return ResponseEntity.ok().body(reserveDetailResponseDTO);
    }

    @GetMapping("/{id}/user")
    public ResponseEntity<List<ReserveResponseDTO>> listReserveBUser(@PathVariable Long id){

        return ResponseEntity.ok().body(
                reserveRestMapper.toResponseList(getReserveUseCase.getReserveByUserId(id))
        );
    }

    @GetMapping("/actives")
    public ResponseEntity<List<ReserveResponseDTO>> listReserveActive(){

        return ResponseEntity.ok().body(
                reserveRestMapper.toResponseList(getReserveUseCase.getActiveReserves())
        );
    }

}
