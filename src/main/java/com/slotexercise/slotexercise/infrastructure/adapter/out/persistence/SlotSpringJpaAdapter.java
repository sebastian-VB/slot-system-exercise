package com.slotexercise.slotexercise.infrastructure.adapter.out.persistence;

import com.slotexercise.slotexercise.domain.model.Slot;
import com.slotexercise.slotexercise.domain.port.out.SlotRepositoryPort;
import com.slotexercise.slotexercise.infrastructure.adapter.out.entity.SlotEntity;
import com.slotexercise.slotexercise.infrastructure.adapter.out.mapper.SlotPersistenceMapper;
import com.slotexercise.slotexercise.infrastructure.adapter.out.repository.SlotRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

@Service
@Transactional
public class SlotSpringJpaAdapter implements SlotRepositoryPort {

    private final SlotRepository slotRepository;
    private final SlotPersistenceMapper slotPersistenceMapper;

    public SlotSpringJpaAdapter(SlotRepository slotRepository, SlotPersistenceMapper slotPersistenceMapper) {
        this.slotRepository = slotRepository;
        this.slotPersistenceMapper = slotPersistenceMapper;
    }

    @Override
    public Optional<Slot> findById(Long id) {
        return Optional.empty();
    }

    @Override
    public List<Slot> findAvialableFrom(LocalDateTime dateFrom) {
        return List.of();
    }

    @Override
    public Slot save(Slot slot) {

        SlotEntity slotDB = slotRepository.save(
                slotPersistenceMapper.toEntity(slot)
        );

        return slotPersistenceMapper.toDomain(slotDB);
    }
}
