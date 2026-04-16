package com.duoc.semana6.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.duoc.semana6.model.Videojuego;
import com.duoc.semana6.service.VideojuegoService;

@RestController
@RequestMapping("/api/videojuegos")
public class VideojuegoController {

    @Autowired
    private VideojuegoService videojuegoService;

    // 1. ListarVideojuegos GET api/videojuegos 
    @GetMapping
    public List<Videojuego> listarVideojuegos() {
        return videojuegoService.listarVideojuegos();
    }

    // 2. BuscarVideojuego GET api/videojuegos/{ID} 
    @GetMapping("/{id}")
    public ResponseEntity<Videojuego> buscarVideojuegoPorId(@PathVariable int id) {
        return videojuegoService.buscarVideojuegoPorId(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    // 3. BuscarVideojuegoPorTitulo GET api/videojuegos/titulo/{titulo} 
    @GetMapping("/titulo/{titulo}")
    public List<Videojuego> buscarVideojuegoPorTitulo(@PathVariable String titulo) {
        return videojuegoService.buscarVideojuegoPorTitulo(titulo);
    }

    // 4. ListarVideojuegosPorPlataforma GET api/videojuegos/plataforma/{plataforma} 
    @GetMapping("/plataforma/{plataforma}")
    public List<Videojuego> listarVideojuegosPorPlataforma(@PathVariable String plataforma) {
        return videojuegoService.listarVideojuegosPorPlataforma(plataforma);
    }
}