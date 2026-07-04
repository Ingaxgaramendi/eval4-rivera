package com.recruitai.evaluacionservice.repository;

import com.recruitai.evaluacionservice.entity.Evaluacion;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface EvaluacionRepository extends JpaRepository < Evaluacion, Long > {
    List < Evaluacion > findByUsuarioId(Long usuarioId);
}
