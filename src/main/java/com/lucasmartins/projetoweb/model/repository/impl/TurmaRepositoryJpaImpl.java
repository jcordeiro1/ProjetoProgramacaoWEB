package com.lucasmartins.projetoweb.model.repository.impl;

import java.util.List;
import java.util.stream.Collectors;

import org.springframework.stereotype.Repository;

import com.lucasmartins.projetoweb.controller.dto.TurmaDto;
import com.lucasmartins.projetoweb.model.Turma;
import com.lucasmartins.projetoweb.model.repository.TurmaDataRepository;
import com.lucasmartins.projetoweb.model.repository.TurmaRepository;

/**
 * Implementação da nossa interface TurmaRepository.
 * Conecta a lógica de negócio com o acesso a dados do Spring.
 */
@Repository("turmaRepositoryImpl") // Nomear o bean é uma boa prática para evitar conflitos
public class TurmaRepositoryJpaImpl implements TurmaRepository {

    private final TurmaDataRepository jpa;

    public TurmaRepositoryJpaImpl(TurmaDataRepository jpa) {
        this.jpa = jpa;
    }

    @Override
    public TurmaDto save(TurmaDto dto) {
        Turma t = toEntity(dto);
        if (dto.getId() == 0) {
            t.setId(null); // Garante que o JPA entenda que é um novo registro (INSERT)
        }
        Turma saved = jpa.save(t);
        return toDto(saved);
    }

    @Override
    public TurmaDto findById(int id) {
        return jpa.findById(id).map(this::toDto).orElse(null);
    }

    @Override
    public List<TurmaDto> findAll() {
        return jpa.findAll().stream().map(this::toDto).collect(Collectors.toList());
    }

    @Override
    public List<TurmaDto> findByNome(String nome) {
        return jpa.findByNomeContainingIgnoreCase(nome).stream().map(this::toDto).collect(Collectors.toList());
    }

    @Override
    public List<TurmaDto> findByPeriodo(String periodo) {
        return jpa.findByPeriodoIgnoreCase(periodo).stream().map(this::toDto).collect(Collectors.toList());
    }

    @Override
    public List<TurmaDto> findByCurso(String curso) {
        return jpa.findByCursoIgnoreCase(curso).stream().map(this::toDto).collect(Collectors.toList());
    }

    @Override
    public void deleteById(int id) {
        jpa.deleteById(id);
    }

    // ---- Mapeadores privados ----
    private Turma toEntity(TurmaDto d) {
        Turma t = new Turma();
        if (d.getId() != 0) {
            t.setId(d.getId());
        }
        t.setNome(d.getNome());
        t.setCurso(d.getCurso());
        t.setPeriodo(d.getPeriodo());
        return t;
    }

    private TurmaDto toDto(Turma t) {
        TurmaDto d = new TurmaDto();
        d.setId(t.getId() == null ? 0 : t.getId());
        d.setNome(t.getNome());
        d.setCurso(t.getCurso());
        d.setPeriodo(t.getPeriodo());
        return d;
    }
}