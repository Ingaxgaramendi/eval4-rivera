package com.recruitai.usuarioservice.dto;

import com.recruitai.usuarioservice.entity.Usuario;
import java.time.LocalDateTime;

public record UsuarioResponse(Long id, String nombre, String email, String rol, LocalDateTime fechaRegistro) {
    public static UsuarioResponse fromEntity(Usuario usuario) {
        return new UsuarioResponse(usuario.getId(), usuario.getNombre(), usuario.getEmail(), usuario.getRol(), usuario.getFechaRegistro());
    }
}
