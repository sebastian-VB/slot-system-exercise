package com.slotexercise.slotexercise.domain.model;

import com.slotexercise.slotexercise.domain.exception.InvalidEmailException;

public class User {

    private final Long id;
    private final String names;
    private final String email;

    public User(Long id, String names, String email) {
        this.id = id;
        this.names = names;
        this.email = email;
    }

    /**
     * Factory method para CREAR un nuevo usuario (valida formato)
     */
    public static User create(String name, String email) {
        validateEmailFormat(email);
        return new User(null, name, email);
    }

    /**
     * Factory method para RECONSTRUIR desde BD (sin validaciones)
     */
    public static User reconstruct(Long id, String name, String email) {
        return new User(id, name, email);
    }

    /**
     * Metodo para actualizar email (valida formato)
     */
    public User updateEmail(String name, String email) {
        validateEmailFormat(email);
        return new User(this.id, name, email);
    }

    /**
     * Validación de FORMATO de email
     */
    private static void validateEmailFormat(String email) {
        if (email == null || email.isBlank()) {
            throw new InvalidEmailException("El email no puede estar vacío");
        }

        String emailRegex = "^[A-Za-z0-9+_.-]+@[A-Za-z0-9.-]+\\.[A-Za-z]{2,}$";
        if (!email.matches(emailRegex)) {
            throw new InvalidEmailException("El formato del email es inválido");
        }
    }

    public Long getId() {
        return id;
    }

    public String getNames() {
        return names;
    }

    public String getEmail() {
        return email;
    }
}
