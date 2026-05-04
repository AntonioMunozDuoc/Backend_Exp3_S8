package com.duoc.LearningPlatformValidation.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;
import com.duoc.LearningPlatformValidation.model.Usuario;
import com.duoc.LearningPlatformValidation.repository.UsuarioRepository;

//  Servicio para manejar la lógica de negocio relacionada con los usuarios
@Service
public class UsuarioService {

    @Autowired
    private UsuarioRepository repo;

    public List<Usuario> getAll() {
        return repo.findAll();
    }

    public Usuario getById(Long id) {
        return repo.findById(id).orElse(null);
    }

    public Usuario save(Usuario obj) {
        return repo.save(obj);
    }

    public Usuario update(Long id, Usuario obj) {
        obj.setId(id);
        return repo.save(obj);
    }

    public void delete(Long id) {
        repo.deleteById(id);
    }
}
