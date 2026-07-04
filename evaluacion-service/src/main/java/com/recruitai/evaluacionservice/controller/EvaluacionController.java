package com.recruitai.evaluacionservice.controller;

import com.recruitai.evaluacionservice.entity.Evaluacion;
import com.recruitai.evaluacionservice.service.EvaluacionService;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/evaluaciones")
public class EvaluacionController {
    private final EvaluacionService evaluacionService;

    public EvaluacionController(EvaluacionService evaluacionService) {
        this.evaluacionService = evaluacionService;
    }

    @PostMapping("/auto/{usuarioId}/{vacanteId}")
    public String registrar(@PathVariable Long usuarioId, @PathVariable Long vacanteId) {
        return evaluacionService.registrarEvaluacion(usuarioId, vacanteId);
    }

    @GetMapping("/usuario/{usuarioId}")
    public List < Evaluacion > listarPorUsuario(@PathVariable Long usuarioId) {
        return evaluacionService.listarPorUsuario(usuarioId);
    }
}
