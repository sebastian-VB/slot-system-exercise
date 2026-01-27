package com.slotexercise.slotexercise.domain.port.out;

import com.slotexercise.slotexercise.domain.model.User;

import java.util.List;
import java.util.Optional;

public interface UserRepositoryPort {

    Optional<User> findById(Long id);
    Optional<User> findByEmail(String email);
    List<User> listUsers();
    User save(User user);
    void delete(Long id);
}
