package com.slotexercise.slotexercise.infrastructure.adapter.out.repository;

import com.slotexercise.slotexercise.domain.model.SlotState;
import com.slotexercise.slotexercise.infrastructure.adapter.out.entity.SlotEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface SlotRepository extends JpaRepository<SlotEntity, Long> {

    List<SlotEntity> findByState(SlotState state);
}
