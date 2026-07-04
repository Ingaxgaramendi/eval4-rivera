package com.recruitai.usuarioservice.service;

import com.recruitai.usuarioservice.dto.LoginRequest;
import com.recruitai.usuarioservice.dto.UsuarioRequest;
import com.recruitai.usuarioservice.dto.UsuarioResponse;
import com.recruitai.usuarioservice.entity.Usuario;
import com.recruitai.usuarioservice.repository.UsuarioRepository;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Optional;

@Service
public class UsuarioService {
    private final UsuarioRepository usuarioRepository;

    public UsuarioService(UsuarioRepository usuarioRepository) {
        this.usuarioRepository = usuarioRepository;
    }

    public UsuarioResponse registrar(UsuarioRequest request) {
        if (usuarioRepository.findByEmail(request.email()).isPresent()) {
            throw new IllegalArgumentException("El email ya está registrado");
        }
        Usuario usuario = new Usuario(request.nombre(), request.email(), request.password(), request.rol() == null ? "CANDIDATO" : request.rol());
        return UsuarioResponse.fromEntity(usuarioRepository.save(usuario));
    }

    public UsuarioResponse login(LoginRequest request) {
        Usuario usuario = usuarioRepository.findByEmail(request.email())
        .orElseThrow(() ->new IllegalArgumentException("Credenciales inválidas"));
        if (!usuario.getPassword().equals(request.password())) {
            throw new IllegalArgumentException("Credenciales inválidas");
        }
        return UsuarioResponse.fromEntity(usuario);
    }

    public List < UsuarioResponse > listar() {
        return usuarioRepository.findAll().stream().map(UsuarioResponse::fromEntity).toList();
    }

    public Optional < UsuarioResponse > obtenerPorId(Long id) {
        return usuarioRepository.findById(id).map(UsuarioResponse::fromEntity);
    }

    public UsuarioResponse actualizar(Long id, UsuarioRequest request) {
        Usuario usuario = usuarioRepository.findById(id).orElseThrow(() ->new IllegalArgumentException("Usuario no encontrado"));
        usuario.setNombre(request.nombre());
        usuario.setEmail(request.email());
        usuario.setPassword(request.password());
        usuario.setRol(request.rol() == null ? usuario.getRol() : request.rol());
        return UsuarioResponse.fromEntity(usuarioRepository.save(usuario));
    }

    public void eliminar(Long id) {
        usuarioRepository.deleteById(id);
    }
}
