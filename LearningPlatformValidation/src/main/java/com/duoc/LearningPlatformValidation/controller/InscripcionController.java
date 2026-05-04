package com.duoc.LearningPlatformValidation.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

import com.duoc.LearningPlatformValidation.model.Inscripcion;
import com.duoc.LearningPlatformValidation.service.InscripcionService;

// Controlador para manejar las operaciones relacionadas con las inscripciones
@RestController
@RequestMapping("/api/inscripciones")
public class InscripcionController {

    @Autowired
    private InscripcionService service;

    // GET por curso
    @GetMapping("/curso/{cursoId}")
    public ResponseEntity<List<Inscripcion>> getByCurso(@PathVariable Long cursoId) {
        return ResponseEntity.ok(service.getByCurso(cursoId));
    }

    // POST
    @PostMapping
    public ResponseEntity<Inscripcion> save(@RequestBody Inscripcion i) {
        return ResponseEntity.status(201).body(service.save(i));
    }

    // DELETE
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        service.delete(id);
        return ResponseEntity.noContent().build();
    }
}