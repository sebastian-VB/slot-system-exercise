package com.slotexercise.slotexercise.application.service;

import com.slotexercise.slotexercise.application.usecase.CreateUserUseCase;
import com.slotexercise.slotexercise.application.usecase.DeleteUserUseCase;
import com.slotexercise.slotexercise.application.usecase.ListUserUseCase;
import com.slotexercise.slotexercise.application.usecase.UpdateUserUseCase;
import com.slotexercise.slotexercise.domain.exception.DuplicateEmailException;
import com.slotexercise.slotexercise.domain.exception.UserNotFoundException;
import com.slotexercise.slotexercise.domain.model.User;
import com.slotexercise.slotexercise.domain.port.out.UserRepositoryPort;

import java.util.List;
import java.util.Optional;

public class UserService implements CreateUserUseCase, ListUserUseCase, UpdateUserUseCase, DeleteUserUseCase {

    private final UserRepositoryPort userRepositoryPort;

    public UserService(UserRepositoryPort userRepositoryPort) {
        this.userRepositoryPort = userRepositoryPort;
    }

    @Override
    public User save(User user) {

        validateEmailUniqueness(user.getEmail(), null);

        return userRepositoryPort.save(user);
    }

    @Override
    public void deleteUser(Long id) {

        User user = userRepositoryPort.findById(id)
                .orElseThrow(() -> new UserNotFoundException("No se encontró el usuario con id: " + id));

        userRepositoryPort.delete(id);
    }

    @Override
    public List<User> listUser() {
        return userRepositoryPort.listUsers();
    }

    @Override
    public User findById(Long id) {

        User user = userRepositoryPort.findById(id)
                .orElseThrow(() -> new UserNotFoundException("No se encontró el usuario con id: " + id));

        return user;
    }

    @Override
    public User updateUser(Long id, User user) {

        User user2 = userRepositoryPort.findById(id)
                .orElseThrow(() -> new UserNotFoundException("No se encontró el usuario con id: " + id));

        validateEmailUniqueness(user.getEmail(), id);

        User updateUser = user2.updateEmail(user.getNames(), user.getEmail());

        return userRepositoryPort.save(updateUser);
    }

    private void validateEmailUniqueness(String email, Long excludeUserId) {
        userRepositoryPort.findByEmail(email)
                .ifPresent(existingUser -> {
                    // Si es un update y el email pertenece al mismo usuario, OK
                    if (excludeUserId != null && existingUser.getId().equals(excludeUserId)) {
                        return;
                    }
                    // Email ya existe en otro usuario
                    throw new DuplicateEmailException(
                            "El email '" + email + "' ya está registrado"
                    );
                });
    }
}
