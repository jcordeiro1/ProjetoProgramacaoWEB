package com.lucasmartins.projetoweb.controller.dto;

import jakarta.validation.Valid;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import java.util.List;

public class TurmaComAlunosDto {

    @NotNull
    @Valid
    private TurmaDto turma;

    @NotEmpty
    private List<@Valid AlunoDto> alunos;

    public TurmaDto getTurma() { return turma; }
    public void setTurma(TurmaDto turma) { this.turma = turma; }

    public List<AlunoDto> getAlunos() { return alunos; }
    public void setAlunos(List<AlunoDto> alunos) { this.alunos = alunos; }
}
