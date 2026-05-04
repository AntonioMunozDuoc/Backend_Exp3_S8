package com.duoc.LearningPlatformValidation.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.duoc.LearningPlatformValidation.model.Usuario;

//  Repositorio para manejar las operaciones de base de datos relacionadas con los usuarios
public interface UsuarioRepository extends JpaRepository<Usuario, Long> {
}
