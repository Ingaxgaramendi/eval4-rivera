package com.recruitai.vacanteservice.dto;

import jakarta.validation.constraints.NotBlank;

public record VacanteRequest(
    @NotBlank(message = "El título es obligatorio") String titulo,
    @NotBlank(message = "La descripción es obligatoria") String descripcion,
    @NotBlank(message = "La empresa es obligatoria") String empresa,
    @NotBlank(message = "La ubicación es obligatoria") String ubicacion
) {}
