package com.slotexercise.slotexercise.infrastructure.adapter.in.mapper;

import com.slotexercise.slotexercise.domain.model.Reserve;
import com.slotexercise.slotexercise.domain.model.Slot;
import com.slotexercise.slotexercise.domain.model.User;
import com.slotexercise.slotexercise.infrastructure.adapter.in.dto.request.ReserveRequestDTO;
import com.slotexercise.slotexercise.infrastructure.adapter.in.dto.response.ReserveDetailResponseDTO;
import com.slotexercise.slotexercise.infrastructure.adapter.in.dto.response.ReserveResponseDTO;
import com.slotexercise.slotexercise.infrastructure.adapter.in.dto.response.SlotResponseDTO;
import com.slotexercise.slotexercise.infrastructure.adapter.in.dto.response.UserResponseDTO;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.stream.Collectors;

@Component
@AllArgsConstructor
public class ReserveRestMapper {

    private final UserRestMapper userRestMapper;
    private final SlotRestMapper slotRestMapper;

    //convertir dto a domain
    public Reserve toDomain(ReserveRequestDTO request){
        if (request == null) {
            return null;
        }

        return Reserve.create(request.user_id(), request.slot_id());
    }

    //convertir domain a dto
    public ReserveResponseDTO toResponse(Reserve domain){
        if (domain == null) {
            return null;
        }

        return new ReserveResponseDTO(
                domain.getId(),
                domain.getDateCreation(),
                domain.getState(),
                domain.getUserId(),
                domain.getSlotId()
        );
    }

    public ReserveDetailResponseDTO toResponseDetail(Reserve reserve, User user, Slot slot){
        if(reserve == null){
            return null;
        }

        UserResponseDTO userResponseDTO = userRestMapper.toResponse(user);
        SlotResponseDTO slotResponseDTO = slotRestMapper.toResponse(slot);

        return new ReserveDetailResponseDTO(
                reserve.getId(),
                reserve.getDateCreation(),
                reserve.getState(),
                userResponseDTO,
                slotResponseDTO
        );
    }

    //convertir lista de doamin a dto
    public List<ReserveResponseDTO> toResponseList(List<Reserve> domainList) {
        if (domainList == null) {
            return null;
        }
        return domainList.stream()
                .map(this::toResponse)
                .collect(Collectors.toList());
    }
}
