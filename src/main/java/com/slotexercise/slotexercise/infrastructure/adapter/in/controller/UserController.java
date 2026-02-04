package com.slotexercise.slotexercise.infrastructure.adapter.in.controller;

import com.slotexercise.slotexercise.application.usecase.CreateUserUseCase;
import com.slotexercise.slotexercise.application.usecase.DeleteUserUseCase;
import com.slotexercise.slotexercise.application.usecase.ListUserUseCase;
import com.slotexercise.slotexercise.application.usecase.UpdateUserUseCase;
import com.slotexercise.slotexercise.domain.model.User;
import com.slotexercise.slotexercise.infrastructure.adapter.in.dto.request.UserRequestDTO;
import com.slotexercise.slotexercise.infrastructure.adapter.in.dto.response.UserResponseDTO;
import com.slotexercise.slotexercise.infrastructure.adapter.in.mapper.UserRestMapper;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/user")
public class UserController {

    private final CreateUserUseCase createUserUseCase;
    private final UpdateUserUseCase updateUserUseCase;
    private final DeleteUserUseCase deleteUserUseCase;
    private final ListUserUseCase listUserUseCase;

    private final UserRestMapper userRestMapper;

    public UserController(
            CreateUserUseCase createUserUseCase,
            UpdateUserUseCase updateUserUseCase,
            DeleteUserUseCase deleteUserUseCase,
            ListUserUseCase listUserUseCase,
            UserRestMapper userRestMapper
    ) {
        this.createUserUseCase = createUserUseCase;
        this.updateUserUseCase = updateUserUseCase;
        this.deleteUserUseCase = deleteUserUseCase;
        this.listUserUseCase = listUserUseCase;
        this.userRestMapper = userRestMapper;
    }

    @PostMapping
    public ResponseEntity<UserResponseDTO> create(@Valid @RequestBody UserRequestDTO userRequestDTO){

        User user = createUserUseCase.save(userRestMapper.toDomain(userRequestDTO));
        return ResponseEntity.ok().body(userRestMapper.toResponse(user));
    }

    @GetMapping
    public ResponseEntity<List<UserResponseDTO>> listUser(){

        List<User> users = listUserUseCase.listUser();
        return ResponseEntity.ok().body(userRestMapper.toResponseList(users));
    }

    @GetMapping("/{id}")
    public ResponseEntity<UserResponseDTO> getUser(@PathVariable Long id){

        User user = listUserUseCase.findById(id);
        return ResponseEntity.ok().body(userRestMapper.toResponse(user));
    }

    @PutMapping("/{id}")
    public ResponseEntity<UserResponseDTO> update(@Valid @RequestBody UserRequestDTO userRequestDTO, @PathVariable Long id){

        User user = updateUserUseCase.updateUser(id, userRestMapper.toDomain(userRequestDTO));
        return ResponseEntity.ok().body(userRestMapper.toResponse(user));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id){

        deleteUserUseCase.deleteUser(id);
        return ResponseEntity.noContent().build();
    }
}
