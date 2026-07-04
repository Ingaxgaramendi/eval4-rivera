package com.recruitai.vacanteservice.repository;

import com.recruitai.vacanteservice.entity.Postulacion;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface PostulacionRepository extends JpaRepository < Postulacion, Long > {
    List < Postulacion > findByUsuarioId(Long usuarioId);
}
