package com.slotexercise.slotexercise.infrastructure.adapter.out.mapper;

import com.slotexercise.slotexercise.domain.model.Reserve;
import com.slotexercise.slotexercise.infrastructure.adapter.out.entity.ReserveEntity;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.stream.Collectors;

@Component
public class ReservePersistenceMapper {

    /**
     * Convierte Entity a Dominio (NO VALIDA - reconstruct)
     */
    public Reserve toDomain(ReserveEntity entity) {
        if (entity == null) {
            return null;
        }
        return Reserve.reconstruct(
                entity.getId(),
                entity.getUserId(),
                entity.getSlotId(),
                entity.getDateCreation(),
                entity.getState()
        );
    }

    /**
     * Convierte Dominio a Entity
     */
    public ReserveEntity toEntity(Reserve domain) {
        if (domain == null) {
            return null;
        }
        ReserveEntity entity = new ReserveEntity();
        entity.setId(domain.getId());
        entity.setUserId(domain.getUserId());
        entity.setSlotId(domain.getSlotId());
        entity.setDateCreation(domain.getDateCreation());
        entity.setState(domain.getState());
        return entity;
    }

    /**
     * Convierte lista de Entity a Dominio
     */
    public List<Reserve> toDomainList(List<ReserveEntity> entityList) {
        if (entityList == null) {
            return null;
        }
        return entityList.stream()
                .map(this::toDomain)
                .collect(Collectors.toList());
    }
}
