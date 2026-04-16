package com.duoc.semana6.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.duoc.semana6.model.Videojuego;
import com.duoc.semana6.repository.VideojuegoRepository;

@Service
public class VideojuegoService {

    @Autowired
    private VideojuegoRepository videojuegoRepository;

    // 1. Listar todos los videojuegos
    public List<Videojuego> listarVideojuegos() {
        return videojuegoRepository.findAll();
    }

    // 2. Buscar un videojuego por su ID
    public Optional<Videojuego> buscarVideojuegoPorId(int id) {
        return videojuegoRepository.findById(id);
    }

    // 3. Buscar videojuegos por título
    public List<Videojuego> buscarVideojuegoPorTitulo(String titulo) {
        return videojuegoRepository.findByTituloContainingIgnoreCase(titulo);
    }

    // 4. Listar videojuegos por plataforma
    public List<Videojuego> listarVideojuegosPorPlataforma(String plataforma) {
        return videojuegoRepository.findByPlataforma(plataforma);
    }
}