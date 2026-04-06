package com.ferreteria;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class TornilloFelizApplication {
    public static void main(String[] args) {
        SpringApplication.run(TornilloFelizApplication.class, args);
        System.out.println("\n========================================");
        System.out.println("🔧 ¡EL TORNILLO FELIZ ESTÁ FUNCIONANDO! 🔧");
        System.out.println("========================================");
        System.out.println("🌐 API: http://localhost:8080/api/productos");
        System.out.println("========================================\n");
    }
}
