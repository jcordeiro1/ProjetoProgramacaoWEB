package com.lucasmartins.projetoweb.controller;

import com.lucasmartins.projetoweb.controller.dto.TurmaComAlunosDto;
import com.lucasmartins.projetoweb.controller.dto.TurmaDto;
import com.lucasmartins.projetoweb.service.TurmaComAlunosService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/turmas")
public class TurmaComAlunosController {

    private final TurmaComAlunosService service;

    public TurmaComAlunosController(TurmaComAlunosService service) {
        this.service = service;
    }

    // Cadastro de Turma (com alunos)
    @PostMapping("/com-alunos")
    @ResponseStatus(HttpStatus.CREATED)
    public TurmaDto cadastrarTurmaComAlunos(@RequestBody @Valid TurmaComAlunosDto payload) {
        return service.cadastrarTurmaComAlunos(payload);
    }
}
