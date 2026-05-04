package com.duoc.LearningPlatformValidation.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

import com.duoc.LearningPlatformValidation.model.Evaluacion;
import com.duoc.LearningPlatformValidation.service.EvaluacionService;

// Controlador para manejar las operaciones relacionadas con las evaluaciones
@RestController
@RequestMapping("/api/evaluaciones")
public class EvaluacionController {

    @Autowired
    private EvaluacionService service;

    // GET ALL
    @GetMapping
    public ResponseEntity<List<Evaluacion>> getAll() {
        return ResponseEntity.ok(service.getAll());
    }

    // GET BY ID
    @GetMapping("/{id}")
    public ResponseEntity<Evaluacion> getById(@PathVariable Long id) {
        Evaluacion e = service.getById(id);
        return (e != null) ? ResponseEntity.ok(e)
                          : ResponseEntity.notFound().build();
    }

    // GET POR CURSO
    @GetMapping("/curso/{cursoId}")
    public ResponseEntity<List<Evaluacion>> getByCurso(@PathVariable Long cursoId) {
        return ResponseEntity.ok(service.getAll()
                .stream()
                .filter(e -> e.getCursoId().equals(cursoId))
                .toList());
    }

    // POST
    @PostMapping
    public ResponseEntity<Evaluacion> save(@RequestBody Evaluacion e) {
        return ResponseEntity.status(201).body(service.save(e));
    }

    // PUT
    @PutMapping("/{id}")
    public ResponseEntity<Evaluacion> update(@PathVariable Long id, @RequestBody Evaluacion e) {
        return ResponseEntity.ok(service.update(id, e));
    }

    // DELETE
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        service.delete(id);
        return ResponseEntity.noContent().build();
    }
}