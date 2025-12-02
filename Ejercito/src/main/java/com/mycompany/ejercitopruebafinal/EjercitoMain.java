package com.mycompany.ejercitopruebafinal;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class EjercitoMain {

    public static void main(String[] args) {

        // Esta línea es la que enciende el "motor" de Spring Boot
        SpringApplication.run(EjercitoMain.class, args);
        System.out.println("--- --- SERVER ON --- ---");
        System.out.println("Accede a la API en http://localhost:8080");
    }
}


