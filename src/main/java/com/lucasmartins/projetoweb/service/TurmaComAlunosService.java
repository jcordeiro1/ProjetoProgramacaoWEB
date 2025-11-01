package com.lucasmartins.projetoweb.service;

import com.lucasmartins.projetoweb.controller.dto.AlunoDto;
import com.lucasmartins.projetoweb.controller.dto.TurmaComAlunosDto;
import com.lucasmartins.projetoweb.controller.dto.TurmaDto;
import com.lucasmartins.projetoweb.model.Aluno;
import com.lucasmartins.projetoweb.model.Turma;
import com.lucasmartins.projetoweb.model.repository.AlunoRepository;
import com.lucasmartins.projetoweb.model.repository.TurmaDataRepository;
import org.springframework.stereotype.Service;

@Service
public class TurmaComAlunosService {

    private final TurmaDataRepository turmaRepo;
    private final AlunoRepository alunoRepo;

    public TurmaComAlunosService(TurmaDataRepository turmaRepo, AlunoRepository alunoRepo) {
        this.turmaRepo = turmaRepo;
        this.alunoRepo = alunoRepo;
    }

    public TurmaDto cadastrarTurmaComAlunos(TurmaComAlunosDto payload) {
        // salva a turma
        Turma t = new Turma();
        t.setNome(payload.getTurma().getNome());
        t.setCurso(payload.getTurma().getCurso());
        t.setPeriodo(payload.getTurma().getPeriodo());
        t = turmaRepo.save(t);

        // salva alunos ligados à turma
        for (AlunoDto a : payload.getAlunos()) {
            Aluno aluno = new Aluno();
            aluno.setNome(a.getNome());
            aluno.setTurma(t);
            alunoRepo.save(aluno);
        }

        // devolve a turma salva como TurmaDto
        TurmaDto dto = new TurmaDto();
        dto.setId(t.getId() == null ? 0 : t.getId());
        dto.setNome(t.getNome());
        dto.setCurso(t.getCurso());
        dto.setPeriodo(t.getPeriodo());
        return dto;
    }
}
