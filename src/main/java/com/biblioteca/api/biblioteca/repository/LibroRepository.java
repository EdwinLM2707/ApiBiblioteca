package com.biblioteca.api.biblioteca.repository;

import com.biblioteca.api.biblioteca.model.Libro;
import org.springframework.data.jpa.repository.JpaRepository;

public interface LibroRepository extends JpaRepository<Libro, Long> {}