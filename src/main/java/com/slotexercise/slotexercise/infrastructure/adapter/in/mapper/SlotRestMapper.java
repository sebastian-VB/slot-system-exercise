package com.slotexercise.slotexercise.infrastructure.adapter.in.mapper;

import com.slotexercise.slotexercise.domain.model.Slot;
import com.slotexercise.slotexercise.domain.model.SlotState;
import com.slotexercise.slotexercise.infrastructure.adapter.in.dto.request.SlotRequestDTO;
import com.slotexercise.slotexercise.infrastructure.adapter.in.dto.response.SlotResponseDTO;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.stream.Collectors;

@Component
public class SlotRestMapper {

    //convertir de DTO a domino
    public Slot toDomain(SlotRequestDTO request){
        if(request == null){
            return null;
        }
        return new Slot(
                null,
                request.dateHour(),
                SlotState.DISPONIBLE
        );
    }

    //convertir de dominio a DTO
    public SlotResponseDTO toResponse(Slot domain){
        if(domain == null){
            return null;
        }
        return new SlotResponseDTO(
                domain.getId(),
                domain.getDateHour(),
                domain.getState()
        );
    }

    //convertir una lista de objetos del dominio a una lista de dtosresponse
    public List<SlotResponseDTO> toResponseList(List<Slot> domainList){
        if(domainList == null){
            return null;
        }

        return domainList.stream()
                .map(this::toResponse)
                .collect(Collectors.toList());
    }
}
