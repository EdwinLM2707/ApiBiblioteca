package com.biblioteca.api.biblioteca.controllers;

import com.biblioteca.api.biblioteca.Dtos.LibroDTO;
import com.biblioteca.api.biblioteca.model.Libro;
import com.biblioteca.api.biblioteca.service.LibroService;
import org.springframework.web.bind.annotation.*;
import org.springframework.beans.factory.annotation.Autowired;

@RestController
@RequestMapping("/libros")
public class LibroController {

    @Autowired
    private LibroService service;

    @PostMapping
    public Libro crear(@RequestBody LibroDTO dto) {
        return service.crear(dto);
    }
}