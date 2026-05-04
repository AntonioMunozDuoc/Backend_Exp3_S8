package com.duoc.LearningPlatformValidation.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;
import com.duoc.LearningPlatformValidation.model.Inscripcion;
import com.duoc.LearningPlatformValidation.repository.InscripcionRepository;

//  Servicio para manejar la lógica de negocio relacionada con las inscripciones
@Service
public class InscripcionService {

    @Autowired
    private InscripcionRepository repo;

    public List<Inscripcion> getAll() {
        return repo.findAll();
    }

    public Inscripcion getById(Long id) {
        return repo.findById(id).orElse(null);
    }

    public Inscripcion save(Inscripcion obj) {
        return repo.save(obj);
    }

    public Inscripcion update(Long id, Inscripcion obj) {
        obj.setId(id);
        return repo.save(obj);
    }

    public void delete(Long id) {
        repo.deleteById(id);
    }

    public List<Inscripcion> getByCurso(Long cursoId) {
        return repo.findByCursoId(cursoId);
    }
}