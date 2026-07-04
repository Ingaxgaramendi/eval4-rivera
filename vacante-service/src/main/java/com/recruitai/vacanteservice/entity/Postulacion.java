package com.recruitai.vacanteservice.entity;

import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "postulaciones")
public class Postulacion {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private Long usuarioId;

    @Column(nullable = false)
    private Long vacanteId;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private EstadoPostulacion estado = EstadoPostulacion.POSTULADO;

    @Column(nullable = false)
    private LocalDateTime fechaPostulacion = LocalDateTime.now();

    public Postulacion() {}

    public Postulacion(Long usuarioId, Long vacanteId) {
        this.usuarioId = usuarioId;
        this.vacanteId = vacanteId;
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
    public EstadoPostulacion getEstado() {
        return estado;
    }
    public void setEstado(EstadoPostulacion estado) {
        this.estado = estado;
    }
    public LocalDateTime getFechaPostulacion() {
        return fechaPostulacion;
    }
}
