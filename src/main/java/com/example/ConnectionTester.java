package com.example;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Component;

/**
 * Este componente executa um teste de conexão simples assim que a aplicação é iniciada.
 * Ele implementa CommandLineRunner, então o método run() é chamado automaticamente.
 */
@Component
public class ConnectionTester implements CommandLineRunner {

    // O Spring Boot configura automaticamente o JdbcTemplate com o DataSource
    // definido no application.properties.
    @Autowired
    private JdbcTemplate jdbcTemplate;

    @Override
    public void run(String... args) throws Exception {
        System.out.println("=================================================");
        System.out.println("INICIANDO TESTE DE CONEXÃO COM O BANCO DE DADOS ORACLE...");
        System.out.println("=================================================");

        try {
            // Executa a query mais simples e universal do Oracle para verificar a conexão.
            // Se esta linha executar sem erro, a conexão está funcionando.
            jdbcTemplate.queryForObject("SELECT 1 FROM DUAL", Integer.class);

            System.out.println();
            System.out.println("*************************************************");
            System.out.println("*** CONEXÃO COM O ORACLE BEM-SUCEDIDA!       ***");
            System.out.println("*************************************************");
            System.out.println();

        } catch (Exception e) {
            // Se ocorrer qualquer erro, a conexão falhou.
            System.err.println();
            System.err.println("!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!");
            System.err.println("!!!  FALHA AO CONECTAR COM O ORACLE.                      !!!");
            System.err.println("!!!  Verifique as configurações no                        !!!");
            System.err.println("!!!  'application.properties' e o erro abaixo:          !!!");
            System.err.println("!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!");
            System.err.println();
            // Imprime o erro detalhado para ajudar no diagnóstico.
            e.printStackTrace();
        }
    }
}
