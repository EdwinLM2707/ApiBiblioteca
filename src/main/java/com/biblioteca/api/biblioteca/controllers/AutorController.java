package com.biblioteca.api.biblioteca.controllers;

import com.biblioteca.api.biblioteca.model.Autor;
import com.biblioteca.api.biblioteca.service.AutorService;
import org.springframework.web.bind.annotation.*;
import org.springframework.beans.factory.annotation.Autowired;

import java.util.List;

@RestController
@RequestMapping("/autores")
public class AutorController {

    @Autowired
    private AutorService service;

    @PostMapping
    public Autor crear(@RequestBody Autor a) {
        return service.crear(a);
    }

    @GetMapping
    public List<Autor> listar() {
        return service.listar();
    }
}
