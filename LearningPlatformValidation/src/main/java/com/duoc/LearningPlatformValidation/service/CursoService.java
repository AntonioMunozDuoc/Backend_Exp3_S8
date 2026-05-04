package com.duoc.LearningPlatformValidation.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;
import com.duoc.LearningPlatformValidation.model.Curso;
import com.duoc.LearningPlatformValidation.repository.CursoRepository;

// Servicio para manejar la lógica de negocio relacionada con los cursos
@Service
public class CursoService {

    @Autowired
    private CursoRepository repo;

    public List<Curso> getAll() {
        return repo.findAll();
    }

    public Curso getById(Long id) {
        return repo.findById(id).orElse(null);
    }

    public Curso save(Curso obj) {
        return repo.save(obj);
    }

    public Curso update(Long id, Curso obj) {
        obj.setId(id);
        return repo.save(obj);
    }

    public void delete(Long id) {
        repo.deleteById(id);
    }
}
