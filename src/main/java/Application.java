package com.pragma;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.autoconfigure.domain.EntityScan;
import org.springframework.data.jpa.repository.config.EnableJpaRepositories;

/*
 * Punto de entrada. Arquitectura en capas estandar:
 * domain (entidades y contratos), application (casos de uso) e
 * infrastructure (adaptadores de entrada y de salida).
 * El escaneo de componentes cubre los tres paquetes raiz del proyecto.
 */
@SpringBootApplication(scanBasePackages = {"domain", "application", "infrastructure"})
@EntityScan("domain")
@EnableJpaRepositories("infrastructure.outbound")
public class Application {

    public static void main(String[] args) {
        SpringApplication.run(Application.class, args);
    }
}