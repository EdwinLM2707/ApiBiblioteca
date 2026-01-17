package com.biblioteca.api.biblioteca.service;

import com.biblioteca.api.biblioteca.Dtos.LibroDTO;
import com.biblioteca.api.biblioteca.model.Autor;
import com.biblioteca.api.biblioteca.model.Libro;
import com.biblioteca.api.biblioteca.repository.AutorRepository;
import com.biblioteca.api.biblioteca.repository.LibroRepository;
import org.springframework.stereotype.Service;
import org.springframework.beans.factory.annotation.Autowired;


@Service
public class LibroService {

    @Autowired
    private LibroRepository libroRepo;

    @Autowired
    private AutorRepository autorRepo;

    public Libro crear(LibroDTO dto) {
        Autor autor = autorRepo.findById(dto.getAutorId()).orElseThrow();

        Libro l = new Libro();
        l.setTitulo(dto.getTitulo());
        l.setAutor(autor);

        return libroRepo.save(l);
    }
}

