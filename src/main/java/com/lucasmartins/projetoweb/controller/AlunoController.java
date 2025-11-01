package com.lucasmartins.projetoweb.controller;

import com.lucasmartins.projetoweb.controller.dto.AlunoDto;
import com.lucasmartins.projetoweb.service.AlunoService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping
public class AlunoController {

    private final AlunoService alunoService;

    public AlunoController(AlunoService alunoService) {
        this.alunoService = alunoService;
    }

    // Cadastro de um ou mais alunos em uma turma
    @PostMapping("/turmas/{turmaId}/alunos")
    @ResponseStatus(HttpStatus.CREATED)
    public List<AlunoDto> adicionarAlunos(
            @PathVariable int turmaId,
            @RequestBody List<@Valid AlunoDto> alunos) {
        return alunoService.adicionarAlunosATurma(turmaId, alunos);
    }

    // Cadastro de um aluno em uma turma
    @PostMapping("/turmas/{turmaId}/aluno")
    @ResponseStatus(HttpStatus.CREATED)
    public AlunoDto adicionarAluno(
            @PathVariable int turmaId,
            @RequestBody @Valid AlunoDto aluno) {
        return alunoService.adicionarAlunoATurma(turmaId, aluno);
    }

    // Busca de todos os alunos da turma
    @GetMapping("/turmas/{turmaId}/alunos")
    @ResponseStatus(HttpStatus.OK)
    public List<AlunoDto> listarPorTurma(@PathVariable int turmaId) {
        return alunoService.listarPorTurma(turmaId);
    }

    // Busca de um aluno por Id
    @GetMapping("/alunos/{alunoId}")
    @ResponseStatus(HttpStatus.OK)
    public AlunoDto buscarPorId(@PathVariable int alunoId) {
        return alunoService.buscarPorId(alunoId);
    }

    // Busca de um aluno por nome
    @GetMapping("/alunos/nome/{nome}")
    @ResponseStatus(HttpStatus.OK)
    public List<AlunoDto> buscarPorNome(@PathVariable String nome) {
        return alunoService.buscarPorNome(nome);
    }
}
