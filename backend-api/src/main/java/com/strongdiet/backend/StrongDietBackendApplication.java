package com.strongdiet.backend;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

/**
 * Entry-point da aplicação Strong-Diet Backend BFF.
 * <p>
 * Utiliza Virtual Threads (Java 21) habilitadas via application.properties.
 */
@SpringBootApplication
public class StrongDietBackendApplication {

    public static void main(String[] args) {
        SpringApplication.run(StrongDietBackendApplication.class, args);
    }
}
