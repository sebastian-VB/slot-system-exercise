package com.slotexercise.slotexercise.infrastructure.adapter.out.persistence;

import com.slotexercise.slotexercise.domain.model.User;
import com.slotexercise.slotexercise.domain.port.out.UserRepositoryPort;
import com.slotexercise.slotexercise.infrastructure.adapter.out.entity.UserEntity;
import com.slotexercise.slotexercise.infrastructure.adapter.out.mapper.UserPersistenceMapper;
import com.slotexercise.slotexercise.infrastructure.adapter.out.repository.UserRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
@Transactional
public class UserSpringJpaAdapter implements UserRepositoryPort {

    private final UserRepository userRepository;
    private final UserPersistenceMapper userPersistenceMapper;

    public UserSpringJpaAdapter(
            UserRepository userRepository,
            UserPersistenceMapper userPersistenceMapper
    ) {
        this.userRepository = userRepository;
        this.userPersistenceMapper = userPersistenceMapper;
    }

    @Override
    public Optional<User> findById(Long id) {
        return userRepository.findById(id)
                .map(userPersistenceMapper::toDomain);
    }

    @Override
    public Optional<User> findByEmail(String email) {
        return userRepository.findByEmail(email)
                .map(userPersistenceMapper::toDomain);
    }

    @Override
    public List<User> listUsers() {
        return userRepository.findAll()
                .stream()
                .map(userPersistenceMapper::toDomain)
                .collect(Collectors.toList());
    }

    @Override
    public User save(User user) {
        UserEntity userEntity = userRepository.save(userPersistenceMapper.toEntity(user));
        return userPersistenceMapper.toDomain(userEntity);
    }

    @Override
    public void delete(Long id) {
        userRepository.deleteById(id);
    }

}
