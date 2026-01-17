package com.biblioteca.api.biblioteca.service;

import com.biblioteca.api.biblioteca.model.Libro;
import com.biblioteca.api.biblioteca.model.Prestamo;
import com.biblioteca.api.biblioteca.model.Usuario;
import com.biblioteca.api.biblioteca.repository.LibroRepository;
import com.biblioteca.api.biblioteca.repository.PrestamoRepository;
import com.biblioteca.api.biblioteca.repository.UsuarioRepository;
import org.springframework.stereotype.Service;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.transaction.annotation.Transactional;


import java.time.LocalDate;

@Service
public class PrestamoService {

    @Autowired
    private PrestamoRepository prestamoRepo;

    @Autowired
    private UsuarioRepository usuarioRepo;

    @Autowired
    private LibroRepository libroRepo;

    @Transactional
    public Prestamo prestar(Long usuarioId, Long libroId) {
        Usuario u = usuarioRepo.findById(usuarioId).orElseThrow();
        Libro l = libroRepo.findById(libroId).orElseThrow();

        Prestamo p = new Prestamo();
        p.setUsuario(u);
        p.setLibro(l);
        p.setFechaPrestamo(LocalDate.now());

        return prestamoRepo.save(p);
    }
}
