package com.recruitai.vacanteservice.dto;

import com.recruitai.vacanteservice.entity.Vacante;
import java.time.LocalDateTime;

public record VacanteResponse(Long id, String titulo, String descripcion, String empresa, String ubicacion, LocalDateTime fechaCreacion) {
    public static VacanteResponse fromEntity(Vacante vacante) {
        return new VacanteResponse(vacante.getId(), vacante.getTitulo(), vacante.getDescripcion(), vacante.getEmpresa(), vacante.getUbicacion(), vacante.getFechaCreacion());
    }
}
