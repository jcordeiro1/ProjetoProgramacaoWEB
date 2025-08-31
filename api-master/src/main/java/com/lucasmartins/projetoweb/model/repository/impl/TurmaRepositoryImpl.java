package com.lucasmartins.projetoweb.model.repository.impl;

import com.lucasmartins.projetoweb.controller.dto.TurmaDto;
import com.lucasmartins.projetoweb.model.repository.TurmaRepository;
import org.springframework.stereotype.Repository;

import java.util.*;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicInteger;

@Repository
public class TurmaRepositoryImpl implements TurmaRepository {

    private final Map<Integer, TurmaDto> store = new ConcurrentHashMap<>();
    private final AtomicInteger seq = new AtomicInteger(1);

    @Override
    public TurmaDto save(TurmaDto dto) {
        // id é primitivo (int): usa 0 como "ainda não persistido"
        if (dto.getId() == 0) {
            dto.setId(seq.getAndIncrement());
        }
        store.put(dto.getId(), copy(dto));
        return copy(dto);
    }

    @Override
    public TurmaDto findById(int id) {
        TurmaDto dto = store.get(id);
        return dto == null ? null : copy(dto);
    }

    @Override
    public List<TurmaDto> findAll() {
        return store.values().stream()
                .map(this::copy)
                .toList();
    }

    @Override
    public List<TurmaDto> findByNome(String nome) {
        String n = nome == null ? "" : nome.toLowerCase();
        return store.values().stream()
                .filter(t -> t.getNome() != null && t.getNome().toLowerCase().contains(n))
                .map(this::copy)
                .toList();
    }

    @Override
    public List<TurmaDto> findByPeriodo(String periodo) {
        String p = periodo == null ? "" : periodo.toLowerCase();
        return store.values().stream()
                .filter(t -> t.getPeriodo() != null && t.getPeriodo().toLowerCase().equals(p))
                .map(this::copy)
                .toList();
    }

    @Override
    public List<TurmaDto> findByCurso(String curso) {
        String c = curso == null ? "" : curso.toLowerCase();
        return store.values().stream()
                .filter(t -> t.getCurso() != null && t.getCurso().toLowerCase().equals(c))
                .map(this::copy)
                .toList();
    }

    @Override
    public void deleteById(int id) {
        store.remove(id);
    }

    private TurmaDto copy(TurmaDto o) {
        TurmaDto x = new TurmaDto();
        x.setId(o.getId());
        x.setNome(o.getNome());
        x.setPeriodo(o.getPeriodo());
        x.setCurso(o.getCurso());
        return x;
    }
}
