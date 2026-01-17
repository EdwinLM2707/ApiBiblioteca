package com.biblioteca.api.biblioteca.controllers;

import com.biblioteca.api.biblioteca.model.Prestamo;
import com.biblioteca.api.biblioteca.service.PrestamoService;
import org.springframework.web.bind.annotation.*;
import org.springframework.beans.factory.annotation.Autowired;


@RestController
@RequestMapping("/prestamos")
public class PrestamoController {

    @Autowired
    private PrestamoService service;

    @PostMapping
    public Prestamo prestar(@RequestParam Long usuarioId,
                            @RequestParam Long libroId) {
        return service.prestar(usuarioId, libroId);
    }
}