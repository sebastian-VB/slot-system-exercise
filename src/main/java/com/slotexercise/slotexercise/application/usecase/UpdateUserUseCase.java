package com.slotexercise.slotexercise.application.usecase;

import com.slotexercise.slotexercise.domain.model.User;

public interface UpdateUserUseCase {

    User updateUser(Long id, User user);
}
