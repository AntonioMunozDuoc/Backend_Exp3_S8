package com.duoc.LearningPlatformValidation.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;
import com.duoc.LearningPlatformValidation.model.Evaluacion;
import com.duoc.LearningPlatformValidation.repository.EvaluacionRepository;

// Servicio para manejar la lógica de negocio relacionada con las evaluaciones
@Service
public class EvaluacionService {

    @Autowired
    private EvaluacionRepository repo;

    public List<Evaluacion> getAll() {
        return repo.findAll();
    }

    public Evaluacion getById(Long id) {
        return repo.findById(id).orElse(null);
    }

    public Evaluacion save(Evaluacion obj) {
        return repo.save(obj);
    }

    public Evaluacion update(Long id, Evaluacion obj) {
        obj.setId(id);
        return repo.save(obj);
    }

    public void delete(Long id) {
        repo.deleteById(id);
    }
}
