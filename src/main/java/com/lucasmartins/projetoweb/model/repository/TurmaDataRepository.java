package com.lucasmartins.projetoweb.model.repository;

import com.lucasmartins.projetoweb.model.Turma;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface TurmaDataRepository extends JpaRepository<Turma, Integer> {
    List<Turma> findByNomeContainingIgnoreCase(String nome);
    List<Turma> findByPeriodoIgnoreCase(String periodo);
    List<Turma> findByCursoIgnoreCase(String curso);
}
