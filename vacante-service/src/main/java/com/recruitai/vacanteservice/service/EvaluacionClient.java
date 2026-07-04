package com.recruitai.vacanteservice.service;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;

@FeignClient(name = "evaluacion-service")
public interface EvaluacionClient {
    @PostMapping("/evaluaciones/auto/{usuarioId}/{vacanteId}")
    String registrarEvaluacion(@PathVariable("usuarioId") Long usuarioId, @PathVariable("vacanteId") Long vacanteId);
}
