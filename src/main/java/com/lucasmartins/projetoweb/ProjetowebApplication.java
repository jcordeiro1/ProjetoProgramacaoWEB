package com.lucasmartins.projetoweb;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication(scanBasePackages = "com.lucasmartins.projetoweb")
public class ProjetowebApplication {
    public static void main(String[] args) {
        SpringApplication.run(ProjetowebApplication.class, args);
    }
}
