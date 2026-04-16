package com.duoc.semana6.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.duoc.semana6.model.Videojuego;

@Repository
public interface VideojuegoRepository extends JpaRepository<Videojuego, Integer> {

    // Método para buscar videojuegos por título (ignorando mayúsculas/minúsculas)
    List<Videojuego> findByTituloContainingIgnoreCase(String titulo);

    // Método para listar videojuegos por plataforma
    List<Videojuego> findByPlataforma(String plataforma);
}