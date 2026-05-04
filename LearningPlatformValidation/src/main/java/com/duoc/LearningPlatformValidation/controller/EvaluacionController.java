package com.duoc.LearningPlatformValidation.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.duoc.LearningPlatformValidation.model.Evaluacion;
import com.duoc.LearningPlatformValidation.service.EvaluacionService;

@RestController
@RequestMapping("/api/evaluaciones")
public class EvaluacionController {

    @Autowired
    private EvaluacionService service;

    @PostMapping
    public ResponseEntity<Evaluacion> save(@RequestBody Evaluacion e) {
        Evaluacion nueva = service.save(e);
        return ResponseEntity.status(201).body(nueva);
    }
}