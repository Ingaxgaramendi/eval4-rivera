package com.recruitai.vacanteservice.service;

import com.recruitai.vacanteservice.dto.VacanteRequest;
import com.recruitai.vacanteservice.dto.VacanteResponse;
import com.recruitai.vacanteservice.entity.Vacante;
import com.recruitai.vacanteservice.repository.VacanteRepository;
import io.github.resilience4j.circuitbreaker.annotation.CircuitBreaker;
import io.github.resilience4j.retry.annotation.Retry;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Optional;

@Service
public class VacanteService {
    private final VacanteRepository vacanteRepository;
    private final EvaluacionClient evaluacionClient;

    public VacanteService(VacanteRepository vacanteRepository, EvaluacionClient evaluacionClient) {
        this.vacanteRepository = vacanteRepository;
        this.evaluacionClient = evaluacionClient;
    }

    public VacanteResponse crear(VacanteRequest request) {
        Vacante vacante = new Vacante(request.titulo(), request.descripcion(), request.empresa(), request.ubicacion());
        return VacanteResponse.fromEntity(vacanteRepository.save(vacante));
    }

    public List < VacanteResponse > listar() {
        return vacanteRepository.findAll().stream().map(VacanteResponse::fromEntity).toList();
    }

    public Optional < VacanteResponse > obtenerPorId(Long id) {
        return vacanteRepository.findById(id).map(VacanteResponse::fromEntity);
    }

    public VacanteResponse actualizar(Long id, VacanteRequest request) {
        Vacante vacante = vacanteRepository.findById(id).orElseThrow(() -> new IllegalArgumentException("Vacante no encontrada"));
        vacante.setTitulo(request.titulo());
        vacante.setDescripcion(request.descripcion());
        vacante.setEmpresa(request.empresa());
        vacante.setUbicacion(request.ubicacion());
        return VacanteResponse.fromEntity(vacanteRepository.save(vacante));
    }

    public void eliminar(Long id) {
        vacanteRepository.deleteById(id);
    }

    @Retry(name = "evaluacionService")
    @CircuitBreaker(name = "evaluacionService", fallbackMethod = "fallbackEvaluacion")
    public String evaluarPostulacion(Long usuarioId, Long vacanteId) {
        return evaluacionClient.registrarEvaluacion(usuarioId, vacanteId);
    }

    public String fallbackEvaluacion(Long usuarioId, Long vacanteId, Exception ex) {
        return "No fue posible evaluar la postulación. Intente nuevamente.";
    }
}
