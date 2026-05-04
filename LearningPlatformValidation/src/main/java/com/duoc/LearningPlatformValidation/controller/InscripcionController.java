package com.duoc.LearningPlatformValidation.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

import com.duoc.LearningPlatformValidation.model.Inscripcion;
import com.duoc.LearningPlatformValidation.service.InscripcionService;

@RestController
@RequestMapping("/api/inscripciones")
public class InscripcionController {

    @Autowired
    private InscripcionService service;

    // GET por curso
    @GetMapping("/curso/{cursoId}")
    public ResponseEntity<List<Inscripcion>> getByCurso(@PathVariable Long cursoId) {
        List<Inscripcion> lista = service.getByCurso(cursoId);
        return ResponseEntity.ok(lista);
    }
}