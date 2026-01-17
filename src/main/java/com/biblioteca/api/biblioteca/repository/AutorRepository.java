package com.biblioteca.api.biblioteca.repository;

import com.biblioteca.api.biblioteca.model.Autor;
import org.springframework.data.jpa.repository.JpaRepository;

public interface AutorRepository extends JpaRepository<Autor, Long> {}
