package com.slotexercise.slotexercise.infrastructure.adapter.in.mapper;

import com.slotexercise.slotexercise.domain.model.User;
import com.slotexercise.slotexercise.infrastructure.adapter.in.dto.request.UserRequestDTO;
import com.slotexercise.slotexercise.infrastructure.adapter.in.dto.response.UserResponseDTO;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.stream.Collectors;

@Component
public class UserRestMapper {

    //convertir de DTO a dominio
    public User toDomain(UserRequestDTO request){
        if(request == null){
            return null;
        }

        return User.create(request.names(), request.email());
    }

    //convertir de dominio a DTO
    public UserResponseDTO toResponse(User domain){
        if(domain == null){
            return null;
        }

        return new UserResponseDTO(
                domain.getId(),
                domain.getNames(),
                domain.getEmail()
        );
    }

    //convertir una lista de objetos del cominio a una lista de dtoresponse
    public List<UserResponseDTO> toResponseList(List<User> domainList){
        if(domainList == null){
            return null;
        }

        return domainList.stream()
                .map(this::toResponse)
                .collect(Collectors.toList());
    }
}
