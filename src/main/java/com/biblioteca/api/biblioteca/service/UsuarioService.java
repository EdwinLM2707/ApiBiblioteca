package com.biblioteca.api.biblioteca.service;

import com.biblioteca.api.biblioteca.Dtos.UsuarioDTO;
import com.biblioteca.api.biblioteca.model.Usuario;
import com.biblioteca.api.biblioteca.repository.UsuarioRepository;
import org.springframework.stereotype.Service;
import org.springframework.beans.factory.annotation.Autowired;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class UsuarioService {

    @Autowired
    private UsuarioRepository repo;

    public UsuarioDTO crear(UsuarioDTO dto) {
        Usuario u = new Usuario();
        u.setNombre(dto.getNombre());
        u = repo.save(u);

        dto.setId(u.getId());
        return dto;
    }

    public List<UsuarioDTO> listar() {
        return repo.findAll().stream()
                .map(u -> new UsuarioDTO(u.getId(), u.getNombre()))
                .collect(Collectors.toList());
    }
}
