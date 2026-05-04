package com.duoc.LearningPlatformValidation.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

import com.duoc.LearningPlatformValidation.model.Usuario;
import com.duoc.LearningPlatformValidation.service.UsuarioService;

// Controlador para manejar las operaciones relacionadas con los usuarios
@RestController
@RequestMapping("/api/usuarios")
public class UsuarioController {

    @Autowired
    private UsuarioService service;

    // GET ALL
    @GetMapping
    public ResponseEntity<List<Usuario>> getAll() {
        List<Usuario> lista = service.getAll();
        return ResponseEntity.ok(lista);
    }

    // GET BY ID
    @GetMapping("/{id}")
    public ResponseEntity<Usuario> getById(@PathVariable Long id) {
        Usuario usuario = service.getById(id);

        if (usuario != null) {
            return ResponseEntity.ok(usuario);
        }

        return ResponseEntity.notFound().build();
    }

    // POST
    @PostMapping
    public ResponseEntity<Usuario> save(@RequestBody Usuario u) {
        Usuario nuevo = service.save(u);
        return ResponseEntity.status(201).body(nuevo);
    }

    // PUT
    @PutMapping("/{id}")
    public ResponseEntity<Usuario> update(@PathVariable Long id, @RequestBody Usuario u) {
        Usuario actualizado = service.update(id, u);

        if (actualizado != null) {
            return ResponseEntity.ok(actualizado);
        }

        return ResponseEntity.notFound().build();
    }

    // DELETE
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        Usuario existente = service.getById(id);

        if (existente != null) {
            service.delete(id);
            return ResponseEntity.noContent().build(); // 204
        }

        return ResponseEntity.notFound().build();
    }
}