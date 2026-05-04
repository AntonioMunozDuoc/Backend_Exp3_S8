package com.duoc.LearningPlatformValidation.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.duoc.LearningPlatformValidation.model.Evaluacion;

// Repositorio para manejar las operaciones de base de datos relacionadas con las evaluaciones
public interface EvaluacionRepository extends JpaRepository<Evaluacion, Long> {
}
