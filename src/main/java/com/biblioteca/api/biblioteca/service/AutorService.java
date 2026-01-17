package com.biblioteca.api.biblioteca.service;

import com.biblioteca.api.biblioteca.model.Autor;
import com.biblioteca.api.biblioteca.repository.AutorRepository;
import org.springframework.stereotype.Service;
import org.springframework.beans.factory.annotation.Autowired;

import java.util.List;

@Service
public class AutorService {

    @Autowired
    private AutorRepository repo;

    public Autor crear(Autor autor) {
        return repo.save(autor);
    }

    public List<Autor> listar() {
        return repo.findAll();
    }
}

