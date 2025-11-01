package com.lucasmartins.projetoweb;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.autoconfigure.domain.EntityScan;
import org.springframework.data.jpa.repository.config.EnableJpaRepositories;

@SpringBootApplication
// aqui você diz onde estão as @Entity
@EntityScan(basePackages = {
        "com.lucasmartins.projetoweb.model.repository.Entity",
        "com.lucasmartins.projetoweb.model"
})
// aqui você diz onde estão os interfaces que estendem JpaRepository
@EnableJpaRepositories(basePackages = {
        "com.lucasmartins.projetoweb.model.repository"
})
public class ProjetowebApplication {

    public static void main(String[] args) {
        SpringApplication.run(ProjetowebApplication.class, args);
    }
}
