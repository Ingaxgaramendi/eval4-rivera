package com.recruitai.evaluacionservice.service;

import com.recruitai.evaluacionservice.entity.Evaluacion;
import com.recruitai.evaluacionservice.repository.EvaluacionRepository;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Random;

@Service
public class EvaluacionService {
    private final EvaluacionRepository evaluacionRepository;
    private final Random random = new Random();

    public EvaluacionService(EvaluacionRepository evaluacionRepository) {
        this.evaluacionRepository = evaluacionRepository;
    }

    public String registrarEvaluacion(Long usuarioId, Long vacanteId) {
        int puntaje = 60 + random.nextInt(41);
        String observacion = puntaje >= 80 ? "Candidato con buen perfil" : "Candidato con perfil aceptable";
        evaluacionRepository.save(new Evaluacion(usuarioId, vacanteId, puntaje, observacion));
        return "Evaluación registrada: puntaje " + puntaje + " - " + observacion;
    }

    public List < Evaluacion > listarPorUsuario(Long usuarioId) {
        return evaluacionRepository.findByUsuarioId(usuarioId);
    }
}
