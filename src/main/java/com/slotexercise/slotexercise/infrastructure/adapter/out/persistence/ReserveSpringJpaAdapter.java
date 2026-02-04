package com.slotexercise.slotexercise.infrastructure.adapter.out.persistence;

import com.slotexercise.slotexercise.domain.model.Reserve;
import com.slotexercise.slotexercise.domain.model.ReserveState;
import com.slotexercise.slotexercise.domain.port.out.ReserveRepositoryPort;
import com.slotexercise.slotexercise.infrastructure.adapter.out.entity.ReserveEntity;
import com.slotexercise.slotexercise.infrastructure.adapter.out.mapper.ReservePersistenceMapper;
import com.slotexercise.slotexercise.infrastructure.adapter.out.repository.ReserveRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
@Transactional
public class ReserveSpringJpaAdapter implements ReserveRepositoryPort {

    private final ReserveRepository reserveRepository;
    private final ReservePersistenceMapper reservePersistenceMapper;

    public ReserveSpringJpaAdapter(ReserveRepository reserveRepository, ReservePersistenceMapper reservePersistenceMapper) {
        this.reserveRepository = reserveRepository;
        this.reservePersistenceMapper = reservePersistenceMapper;
    }

    @Override
    public Reserve save(Reserve reserve) {

        ReserveEntity reserveEntity = reserveRepository.save(
                reservePersistenceMapper.toEntity(reserve)
        );

        return reservePersistenceMapper.toDomain(reserveEntity);
    }

    @Override
    public Optional<Reserve> findById(Long id) {
        return reserveRepository.findById(id)
                .map(reservePersistenceMapper::toDomain);
    }

    @Override
    public Optional<Reserve> findActiveReserveBySlotId(Long id) {
        return reserveRepository.findActiveReserveBySlotId(id, ReserveState.ACTIVA)
                .map(reservePersistenceMapper::toDomain);
    }

    @Override
    public List<Reserve> listReserve() {
        return reserveRepository.findAll().stream()
                .map(reservePersistenceMapper::toDomain)
                .collect(Collectors.toList());
    }

    @Override
    public List<Reserve> findByUserId(Long userId) {
        return reserveRepository.findByUserId(userId).stream()
                .map(reservePersistenceMapper::toDomain)
                .collect(Collectors.toList());
    }

    @Override
    public List<Reserve> findByState(ReserveState state) {
        return reserveRepository.findByState(state).stream()
                .map(reservePersistenceMapper::toDomain)
                .collect(Collectors.toList());
    }

    @Override
    public void deleteById(Long id) {
        reserveRepository.deleteById(id);
    }
}
