package com.slotexercise.slotexercise.infrastructure.adapter.in.dto.request;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public record UserRequestDTO(

    @NotBlank(message = "Nombre debe ser obligatorio")
    @Size(min = 3, message = "Debe de contener 3 o más caracteres")
    String names,

    @Email(message = "Debe tener formato de email")
    @NotBlank(message = "Email debe ser requerido")
    String email
) {}
