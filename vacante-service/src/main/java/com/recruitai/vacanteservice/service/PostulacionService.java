package com.recruitai.vacanteservice.service;

import com.recruitai.vacanteservice.entity.Postulacion;
import com.recruitai.vacanteservice.entity.EstadoPostulacion;
import com.recruitai.vacanteservice.repository.PostulacionRepository;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class PostulacionService {
    private final PostulacionRepository postulacionRepository;

    public PostulacionService(PostulacionRepository postulacionRepository) {
        this.postulacionRepository = postulacionRepository;
    }

    public Postulacion postular(Long usuarioId, Long vacanteId) {
        Postulacion postulacion = new Postulacion(usuarioId, vacanteId);
        return postulacionRepository.save(postulacion);
    }

    public List < Postulacion > listarPorUsuario(Long usuarioId) {
        return postulacionRepository.findByUsuarioId(usuarioId);
    }

    public Postulacion actualizarEstado(Long id, EstadoPostulacion estado) {
        Postulacion postulacion = postulacionRepository.findById(id).orElseThrow(() -> new IllegalArgumentException("Postulación no encontrada"));
        postulacion.setEstado(estado);
        return postulacionRepository.save(postulacion);
    }
}
