package com.duoc.LearningPlatformValidation.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;
import com.duoc.LearningPlatformValidation.model.Inscripcion;

// Repositorio para manejar las operaciones de base de datos relacionadas con las inscripciones
public interface InscripcionRepository extends JpaRepository<Inscripcion, Long> {

    //Método necesario para el endpoint
    List<Inscripcion> findByCursoId(Long cursoId);

}