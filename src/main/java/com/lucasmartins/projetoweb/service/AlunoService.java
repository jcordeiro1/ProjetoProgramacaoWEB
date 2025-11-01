package com.lucasmartins.projetoweb.service;

import com.lucasmartins.projetoweb.controller.dto.AlunoDto;
import com.lucasmartins.projetoweb.model.Aluno;
import com.lucasmartins.projetoweb.model.Turma;
import com.lucasmartins.projetoweb.model.repository.AlunoRepository;
import com.lucasmartins.projetoweb.model.repository.TurmaDataRepository;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class AlunoService {

    private final AlunoRepository alunoRepo;
    private final TurmaDataRepository turmaRepo;

    public AlunoService(AlunoRepository alunoRepo, TurmaDataRepository turmaRepo) {
        this.alunoRepo = alunoRepo;
        this.turmaRepo = turmaRepo;
    }

    public List<AlunoDto> adicionarAlunosATurma(int turmaId, List<AlunoDto> alunos) {
        Turma turma = turmaRepo.findById(turmaId)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Turma não encontrada."));
        List<Aluno> salvos = alunos.stream().map(a -> {
            Aluno al = new Aluno();
            al.setNome(a.getNome());
            al.setTurma(turma);
            return alunoRepo.save(al);
        }).collect(Collectors.toList());
        return salvos.stream().map(this::toDto).collect(Collectors.toList());
    }

    public AlunoDto adicionarAlunoATurma(int turmaId, AlunoDto aluno) {
        Turma turma = turmaRepo.findById(turmaId)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Turma não encontrada."));
        Aluno entity = new Aluno();
        entity.setNome(aluno.getNome());
        entity.setTurma(turma);
        return toDto(alunoRepo.save(entity));
    }

    public List<AlunoDto> listarPorTurma(int turmaId) {
        if (!turmaRepo.existsById(turmaId)) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Turma não encontrada.");
        }
        return alunoRepo.findByTurmaId(turmaId).stream().map(this::toDto).collect(Collectors.toList());
    }

    public AlunoDto buscarPorId(int alunoId) {
        Aluno a = alunoRepo.findById(alunoId)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Aluno não encontrado."));
        return toDto(a);
    }

    public List<AlunoDto> buscarPorNome(String nome) {
        return alunoRepo.findByNomeContainingIgnoreCase(nome).stream().map(this::toDto).collect(Collectors.toList());
    }

    private AlunoDto toDto(Aluno a) {
        AlunoDto d = new AlunoDto();
        d.setId(a.getId() == null ? 0 : a.getId());
        d.setNome(a.getNome());
        return d;
    }
}
