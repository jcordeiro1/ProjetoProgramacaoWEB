package com.lucasmartins.projetoweb.model.repository;

import java.util.List;

import com.lucasmartins.projetoweb.controller.dto.TurmaDto;

/**
 * Interface que define as operações de negócio para Turma.
 * Usa DTOs para se comunicar com as camadas superiores (Controller).
 */
public interface TurmaRepository {
    TurmaDto save(TurmaDto dto);
    TurmaDto findById(int id);
    List<TurmaDto> findAll();
    List<TurmaDto> findByNome(String nome);
    List<TurmaDto> findByPeriodo(String periodo);
    List<TurmaDto> findByCurso(String curso);
    void deleteById(int id);
}