package com.slotexercise.slotexercise.application.usecase;

import com.slotexercise.slotexercise.domain.model.User;

public interface CreateUserUseCase {

    User save(User user);
}
