package com.lucasmartins.projetoweb.controller;

import com.lucasmartins.projetoweb.controller.dto.TurmaDto;
import com.lucasmartins.projetoweb.service.TurmaService;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;

@RestController
@RequestMapping("/turmas")
public class TurmaController {

    private final TurmaService turmaService;

    public TurmaController(TurmaService turmaService) {
        this.turmaService = turmaService;
    }

    // Criar turma
    @PostMapping
    @ResponseStatus(code = HttpStatus.CREATED)
    public TurmaDto cadastrarTurma(@RequestBody TurmaDto turmaDto) {
        return turmaService.cadastrarTurma(turmaDto);
    }

    // Buscar por ID
    @GetMapping("/{turmaId}")
    @ResponseStatus(code = HttpStatus.OK)
    public TurmaDto buscarTurma(@PathVariable int turmaId) {
        return turmaService.findById(turmaId);
    }

    // 1) Todas as turmas
    @GetMapping
    @ResponseStatus(code = HttpStatus.OK)
    public List<TurmaDto> listarTodas() {
        List<TurmaDto> turmas = turmaService.findAll();
        if (turmas.isEmpty()) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Nenhuma turma cadastrada.");
        }
        return turmas;
    }

    // 2) Por nome (lista)
    @GetMapping("/nome/{nome}")
    @ResponseStatus(code = HttpStatus.OK)
    public List<TurmaDto> buscarPorNome(@PathVariable String nome) {
        List<TurmaDto> turmas = turmaService.findByNome(nome);
        if (turmas.isEmpty()) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND,
                    "Nenhuma turma encontrada com o nome informado.");
        }
        return turmas;
    }

    // 3) Por período (lista)
    @GetMapping("/periodo/{periodo}")
    @ResponseStatus(code = HttpStatus.OK)
    public List<TurmaDto> buscarPorPeriodo(@PathVariable String periodo) {
        List<TurmaDto> turmas = turmaService.findByPeriodo(periodo);
        if (turmas.isEmpty()) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND,
                    "Nenhuma turma encontrada para o período informado.");
        }
        return turmas;
    }

    // 4) Por curso (lista)
    @GetMapping("/curso/{curso}")
    @ResponseStatus(code = HttpStatus.OK)
    public List<TurmaDto> buscarPorCurso(@PathVariable String curso) {
        List<TurmaDto> turmas = turmaService.findByCurso(curso);
        if (turmas.isEmpty()) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND,
                    "Nenhuma turma encontrada para o curso informado.");
        }
        return turmas;
    }

    // 5) Deletar por ID
    @DeleteMapping("/{turmaId}")
    @ResponseStatus(code = HttpStatus.NO_CONTENT)
    public void deletarPorId(@PathVariable int turmaId) {
        boolean deletou = turmaService.deleteById(turmaId);
        if (!deletou) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND,
                    "Nenhuma turma encontrada com o ID informado.");
        }
    }
}
