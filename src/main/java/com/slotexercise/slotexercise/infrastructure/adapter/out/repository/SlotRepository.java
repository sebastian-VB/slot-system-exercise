package com.slotexercise.slotexercise.infrastructure.adapter.out.repository;

import com.slotexercise.slotexercise.infrastructure.adapter.out.entity.SlotEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface SlotRepository extends JpaRepository<SlotEntity, Long> {
}
