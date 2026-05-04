package com.duoc.LearningPlatformValidation.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.duoc.LearningPlatformValidation.model.Curso;

// Repositorio para manejar las operaciones de base de datos relacionadas con los cursos
public interface CursoRepository extends JpaRepository<Curso, Long> {
}
