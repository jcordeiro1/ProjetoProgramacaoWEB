package com.lucasmartins.projetoweb.model.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.lucasmartins.projetoweb.model.Turma;

/**
 * Interface do Spring Data JPA.
 * Fala diretamente com o banco de dados e trabalha com a Entidade Turma.
 */
@Repository
public interface TurmaDataRepository extends JpaRepository<Turma, Integer> {

    List<Turma> findByNomeContainingIgnoreCase(String nome);
    List<Turma> findByPeriodoIgnoreCase(String periodo);
    List<Turma> findByCursoIgnoreCase(String curso);
}