package com.lucasmartins.projetoweb.service;

import com.lucasmartins.projetoweb.controller.dto.TurmaDto;
import com.lucasmartins.projetoweb.model.repository.TurmaRepository;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;

@Service
public class TurmaService {

    private final TurmaRepository turmaRepository;

    public TurmaService(TurmaRepository turmaRepository) {
        this.turmaRepository = turmaRepository;
    }

    public TurmaDto cadastrarTurma(TurmaDto turmaDto) {
        return turmaRepository.save(turmaDto);
    }

    public TurmaDto findById(int turmaId) {
        TurmaDto dto = turmaRepository.findById(turmaId);
        if (dto == null) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Turma não encontrada.");
        }
        return dto;
    }

    public List<TurmaDto> findAll() {
        return turmaRepository.findAll();
    }

    public List<TurmaDto> findByNome(String nome) {
        return turmaRepository.findByNome(nome);
    }

    public List<TurmaDto> findByPeriodo(String periodo) {
        return turmaRepository.findByPeriodo(periodo);
    }

    public List<TurmaDto> findByCurso(String curso) {
        return turmaRepository.findByCurso(curso);
    }

    public boolean deleteById(int turmaId) {
        TurmaDto dto = turmaRepository.findById(turmaId);
        if (dto == null) return false;
        turmaRepository.deleteById(turmaId);
        return true;
    }
}
