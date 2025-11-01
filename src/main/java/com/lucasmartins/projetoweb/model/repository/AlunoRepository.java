package com.lucasmartins.projetoweb.model.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.lucasmartins.projetoweb.model.Aluno;

public interface AlunoRepository extends JpaRepository<Aluno, Integer> {
    List<Aluno> findByTurmaId(Integer turmaId);
    List<Aluno> findByNomeContainingIgnoreCase(String nome);
}
