package com.biblioteca.api.biblioteca.repository;

import com.biblioteca.api.biblioteca.model.Prestamo;
import org.springframework.data.jpa.repository.JpaRepository;

public interface PrestamoRepository extends JpaRepository<Prestamo, Long> {}