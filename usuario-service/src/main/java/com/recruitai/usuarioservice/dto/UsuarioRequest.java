package com.recruitai.usuarioservice.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;

public record UsuarioRequest(
    @NotBlank(message = "El nombre es obligatorio") String nombre,
    @NotBlank(message = "El email es obligatorio") @Email(message = "Email inválido") String email,
    @NotBlank(message = "La contraseña es obligatoria") String password,
    String rol
) {}
