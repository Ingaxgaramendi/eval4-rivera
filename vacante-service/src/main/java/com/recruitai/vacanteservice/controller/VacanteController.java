package com.recruitai.vacanteservice.controller;

import com.recruitai.vacanteservice.dto.VacanteRequest;
import com.recruitai.vacanteservice.dto.VacanteResponse;
import com.recruitai.vacanteservice.service.VacanteService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/vacantes")
public class VacanteController {
    private final VacanteService vacanteService;

    public VacanteController(VacanteService vacanteService) {
        this.vacanteService = vacanteService;
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public VacanteResponse crear(@Valid @RequestBody VacanteRequest request) {
        return vacanteService.crear(request);
    }

    @GetMapping
    public List < VacanteResponse > listar() {
        return vacanteService.listar();
    }

    @GetMapping("/{id}")
    public VacanteResponse obtener(@PathVariable Long id) {
        return vacanteService.obtenerPorId(id).orElseThrow(() -> new IllegalArgumentException("Vacante no encontrada"));
    }

    @PutMapping("/{id}")
    public VacanteResponse actualizar(@PathVariable Long id, @Valid @RequestBody VacanteRequest request) {
        return vacanteService.actualizar(id, request);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void eliminar(@PathVariable Long id) {
        vacanteService.eliminar(id);
    }

    @PostMapping("/postular/{usuarioId}/{vacanteId}")
    public String postular(@PathVariable Long usuarioId, @PathVariable Long vacanteId) {
        return vacanteService.evaluarPostulacion(usuarioId, vacanteId);
    }
}
