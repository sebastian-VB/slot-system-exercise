package com.slotexercise.slotexercise.infrastructure.adapter.out.mapper;

import com.slotexercise.slotexercise.domain.model.User;
import com.slotexercise.slotexercise.infrastructure.adapter.out.entity.UserEntity;
import org.springframework.stereotype.Component;

@Component
public class UserPersistenceMapper {

    //convertir de entidad jpa a dominio
    public User toDomain(UserEntity entity){
        if(entity == null) {
            return null;
        }

        return User.reconstruct(
                entity.getId(),
                entity.getNames(),
                entity.getEmail()
        );
    }

    //convertir un objeto del dominio a entidad jpa
    public UserEntity toEntity(User domain){
        if (domain == null) {
            return null;
        }

        UserEntity entity = new UserEntity();
        entity.setId(domain.getId());
        entity.setNames(domain.getNames());
        entity.setEmail(domain.getEmail());

        return entity;
    }

    //Actualiza una entidad existente con los datos del dominio

    //Convierte una lista de Entidades a lista de objetos de Dominio

    //Convierte una lista de objetos de Dominio a lista de Entidades
}
