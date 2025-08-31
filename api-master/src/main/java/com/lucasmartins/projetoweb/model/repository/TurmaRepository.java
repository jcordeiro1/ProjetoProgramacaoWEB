package com.lucasmartins.projetoweb.model.repository;

import com.lucasmartins.projetoweb.controller.dto.TurmaDto;
import java.util.List;

public interface TurmaRepository {
    TurmaDto save(TurmaDto dto);
    TurmaDto findById(int id);
    List<TurmaDto> findAll();
    List<TurmaDto> findByNome(String nome);
    List<TurmaDto> findByPeriodo(String periodo);
    List<TurmaDto> findByCurso(String curso);
    void deleteById(int id);
}
// import org.springframework.http.HttpStatus;