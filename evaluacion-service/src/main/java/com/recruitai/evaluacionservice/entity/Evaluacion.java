package com.recruitai.evaluacionservice.entity;

import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "evaluaciones")
public class Evaluacion {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private Long usuarioId;

    @Column(nullable = false)
    private Long vacanteId;

    @Column(nullable = false)
    private Integer puntaje;

    @Column(nullable = false)
    private String observacion;

    @Column(nullable = false)
    private LocalDateTime fecha = LocalDateTime.now();

    public Evaluacion() {}

    public Evaluacion(Long usuarioId, Long vacanteId, Integer puntaje, String observacion) {
        this.usuarioId = usuarioId;
        this.vacanteId = vacanteId;
        this.puntaje = puntaje;
        this.observacion = observacion;
    }

    public Long getId() {
        return id;
    }
    public Long getUsuarioId() {
        return usuarioId;
    }
    public Long getVacanteId() {
        return vacanteId;
    }
    public Integer getPuntaje() {
        return puntaje;
    }
    public String getObservacion() {
        return observacion;
    }
    public LocalDateTime getFecha() {
        return fecha;
    }
}
