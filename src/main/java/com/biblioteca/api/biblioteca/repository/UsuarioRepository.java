package com.biblioteca.api.biblioteca.repository;

import com.biblioteca.api.biblioteca.model.Usuario;
import org.springframework.data.jpa.repository.JpaRepository;

public interface UsuarioRepository extends JpaRepository<Usuario, Long> {}