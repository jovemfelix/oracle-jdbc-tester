package com.example;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
// Importe a classe de autoconfiguração do R2DBC
import org.springframework.boot.autoconfigure.r2dbc.R2dbcAutoConfiguration;


/**
 * Classe principal que inicializa a aplicação Spring Boot.
 */
@SpringBootApplication
public class OracleTestApplication {

    public static void main(String[] args) {
        SpringApplication.run(OracleTestApplication.class, args);
    }
}
