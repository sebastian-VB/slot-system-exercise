package com.slotexercise.slotexercise.infrastructure.adapter.out.mapper;

import com.slotexercise.slotexercise.domain.model.Slot;
import com.slotexercise.slotexercise.infrastructure.adapter.out.entity.SlotEntity;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.stream.Collectors;

@Component
public class SlotPersistenceMapper {

    //convertir de entidad jpa a dominio
    public Slot toDomain(SlotEntity entity) {
        if (entity == null) {
            return null;
        }
        return Slot.reconstruct(
                entity.getId(),
                entity.getDateHour(),
                entity.getState()
        );
    }

    //convertir un objeto del dominio a entidad jpa
    public SlotEntity toEntity(Slot domain) {
        if (domain == null) {
            return null;
        }
        SlotEntity entity = new SlotEntity();
        entity.setId(domain.getId());
        entity.setDateHour(domain.getDateHour());
        entity.setState(domain.getState());
        return entity;
    }

    /**
     * Actualiza una entidad existente con los datos del dominio
     * Útil para operaciones de actualización sin perder la referencia de JPA
     */
    public void updateEntity(Slot domain, SlotEntity entity) {
        if (domain == null || entity == null) {
            return;
        }
        entity.setDateHour(domain.getDateHour());
        entity.setState(domain.getState());

    }

    /**
     * Convierte una lista de Entidades a lista de objetos de Dominio
     */
    public List<Slot> toDomainList(List<SlotEntity> entityList) {
        if (entityList == null) {
            return null;
        }
        return entityList.stream()
                .map(this::toDomain)
                .collect(Collectors.toList());
    }

    /**
     * Convierte una lista de objetos de Dominio a lista de Entidades
     */
    public List<SlotEntity> toEntityList(List<Slot> domainList) {
        if (domainList == null) {
            return null;
        }
        return domainList.stream()
                .map(this::toEntity)
                .collect(Collectors.toList());
    }
}
