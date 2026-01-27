package com.slotexercise.slotexercise.application.usecase;

import com.slotexercise.slotexercise.domain.model.User;

import java.util.List;
import java.util.Optional;

public interface ListUserUseCase {

    List<User> listUser();
    User findById(Long id);
}
