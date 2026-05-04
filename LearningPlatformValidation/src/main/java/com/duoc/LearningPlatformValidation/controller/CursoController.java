package com.duoc.LearningPlatformValidation.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

import com.duoc.LearningPlatformValidation.model.Curso;
import com.duoc.LearningPlatformValidation.service.CursoService;

// Controlador para manejar las operaciones relacionadas con los cursos
@RestController
@RequestMapping("/api/cursos")
public class CursoController {

    @Autowired
    private CursoService service;

    // GET ALL
    @GetMapping
    public ResponseEntity<List<Curso>> getAll() {
        return ResponseEntity.ok(service.getAll());
    }

    // GET BY ID
    @GetMapping("/{id}")
    public ResponseEntity<Curso> getById(@PathVariable Long id) {
        Curso curso = service.getById(id);
        return (curso != null) ? ResponseEntity.ok(curso)
                              : ResponseEntity.notFound().build();
    }

    // POST
    @PostMapping
    public ResponseEntity<Curso> save(@RequestBody Curso c) {
        return ResponseEntity.status(201).body(service.save(c));
    }

    // PUT
    @PutMapping("/{id}")
    public ResponseEntity<Curso> update(@PathVariable Long id, @RequestBody Curso c) {
        Curso actualizado = service.update(id, c);
        return (actualizado != null) ? ResponseEntity.ok(actualizado)
                                    : ResponseEntity.notFound().build();
    }

    // DELETE
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        service.delete(id);
        return ResponseEntity.noContent().build();
    }
}