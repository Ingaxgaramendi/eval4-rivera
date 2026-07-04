package com.recruitai.vacanteservice.controller;

import com.recruitai.vacanteservice.entity.EstadoPostulacion;
import com.recruitai.vacanteservice.entity.Postulacion;
import com.recruitai.vacanteservice.service.PostulacionService;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/postulaciones")
public class PostulacionController {
    private final PostulacionService postulacionService;

    public PostulacionController(PostulacionService postulacionService) {
        this.postulacionService = postulacionService;
    }

    @PostMapping("/{usuarioId}/{vacanteId}")
    public Postulacion postular(@PathVariable Long usuarioId, @PathVariable Long vacanteId) {
        return postulacionService.postular(usuarioId, vacanteId);
    }

    @GetMapping("/usuario/{usuarioId}")
    public List < Postulacion > listarPorUsuario(@PathVariable Long usuarioId) {
        return postulacionService.listarPorUsuario(usuarioId);
    }

    @PutMapping("/{id}/estado")
    public Postulacion actualizarEstado(@PathVariable Long id, @RequestParam EstadoPostulacion estado) {
        return postulacionService.actualizarEstado(id, estado);
    }
}
