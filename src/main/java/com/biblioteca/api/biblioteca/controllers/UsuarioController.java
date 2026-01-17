package com.biblioteca.api.biblioteca.controllers;

import com.biblioteca.api.biblioteca.Dtos.UsuarioDTO;
import com.biblioteca.api.biblioteca.service.UsuarioService;
import org.springframework.web.bind.annotation.*;
import org.springframework.beans.factory.annotation.Autowired;

import java.util.List;

@RestController
@RequestMapping("/usuarios")
public class UsuarioController {

    @Autowired
    private UsuarioService service;

    @PostMapping
    public UsuarioDTO crear(@RequestBody UsuarioDTO dto) {
        return service.crear(dto);
    }

    @GetMapping
    public List<UsuarioDTO> listar() {
        return service.listar();
    }
}