package com.slotexercise.slotexercise.infrastructure.adapter.out.repository;

import com.slotexercise.slotexercise.domain.model.ReserveState;
import com.slotexercise.slotexercise.infrastructure.adapter.out.entity.ReserveEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface ReserveRepository extends JpaRepository<ReserveEntity, Long> {

    List<ReserveEntity> findByUserId(Long userId);

    List<ReserveEntity> findBySlotId(Long slotId);

    List<ReserveEntity> findByState(ReserveState state);

    @Query("""
            SELECT r FROM ReserveEntity r 
            WHERE r.slotId = :slotId AND r.state = :state 
    """)
    Optional<ReserveEntity> findActiveReserveBySlotId(
            @Param("slotId") Long slotId,
            @Param("state") ReserveState state
    );
}
