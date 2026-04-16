package com.duoc.semana6;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import com.duoc.semana6.model.Videojuego;
import com.duoc.semana6.repository.VideojuegoRepository;

@Component
public class DataLoader implements CommandLineRunner {

    @Autowired
    private VideojuegoRepository videojuegoRepository;

    @Override
    public void run(String... args) throws Exception {
        
        // Precarga 5 videojuegos de ejemplo en la base de datos H2 al iniciar la app
        videojuegoRepository.save(new Videojuego("The Legend of Zelda: Tears of the Kingdom", 59990, "Nintendo Switch", true));
        videojuegoRepository.save(new Videojuego("God of War Ragnarök", 54990, "PlayStation 5", true));
        videojuegoRepository.save(new Videojuego("Elden Ring", 48990, "PC", true));
        videojuegoRepository.save(new Videojuego("Hollow Knight", 14990, "PC", true));
        videojuegoRepository.save(new Videojuego("Super Mario Bros. Wonder", 54990, "Nintendo Switch", false));
        
        System.out.println("--- Base de datos H2 precargada con videojuegos de ejemplo ---");
    }
}