package com.recruitai.vacanteservice.repository;

import com.recruitai.vacanteservice.entity.Vacante;
import org.springframework.data.jpa.repository.JpaRepository;

public interface VacanteRepository extends JpaRepository < Vacante, Long > {}
