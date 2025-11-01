package com.lucasmartins.projetoweb.model.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.lucasmartins.projetoweb.model.repository.entity.TurmaEntity;

@Repository
public interface TurmaRepository extends JpaRepository<TurmaEntity, Integer> {

    TurmaEntity findByNome(String nome);
}
