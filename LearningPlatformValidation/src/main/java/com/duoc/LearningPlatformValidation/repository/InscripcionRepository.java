package com.duoc.LearningPlatformValidation.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;
import com.duoc.LearningPlatformValidation.model.Inscripcion;

public interface InscripcionRepository extends JpaRepository<Inscripcion, Long> {

    // 🔥 Método necesario para tu endpoint
    List<Inscripcion> findByCursoId(Long cursoId);

}