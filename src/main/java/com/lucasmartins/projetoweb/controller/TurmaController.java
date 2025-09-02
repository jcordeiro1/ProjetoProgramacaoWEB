package com.lucasmartins.projetoweb.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.lucasmartins.projetoweb.controller.dto.TurmaDto;
import com.lucasmartins.projetoweb.model.repository.TurmaRepository;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/turmas")
public class TurmaController {

    // Injeta a nossa implementação específica (TurmaRepositoryJpaImpl)
    private final TurmaRepository repository;

    public TurmaController(@Qualifier("turmaRepositoryImpl") TurmaRepository repository) {
        this.repository = repository;
    }

    @GetMapping
    public List<TurmaDto> findAll(
            @RequestParam(required = false) String nome,
            @RequestParam(required = false) String curso,
            @RequestParam(required = false) String periodo) {
        if (nome != null) return repository.findByNome(nome);
        if (curso != null) return repository.findByCurso(curso);
        if (periodo != null) return repository.findByPeriodo(periodo);
        return repository.findAll();
    }

    @GetMapping("/{id}")
    public ResponseEntity<TurmaDto> findById(@PathVariable int id) {
        TurmaDto turma = repository.findById(id);
        if (turma == null) {
            return ResponseEntity.notFound().build(); // Retorna 404
        }
        return ResponseEntity.ok(turma); // Retorna 200
    }

    @PostMapping
    public TurmaDto save(@Valid @RequestBody TurmaDto turma) {
        // @Valid ativa a validação no DTO. Se falhar, retorna 400
        return repository.save(turma);
    }

    @PutMapping("/{id}")
    public ResponseEntity<TurmaDto> update(@PathVariable int id, @Valid @RequestBody TurmaDto turmaDto) {
        if (repository.findById(id) == null) {
            return ResponseEntity.notFound().build(); // Retorna 404 se não existir
        }
        turmaDto.setId(id);
        TurmaDto turmaSalva = repository.save(turmaDto);
        return ResponseEntity.ok(turmaSalva);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteById(@PathVariable int id) {
        if (repository.findById(id) == null) {
            return ResponseEntity.notFound().build(); // Retorna 404
        }
        repository.deleteById(id);
        return ResponseEntity.noContent().build(); // Retorna 204
    }
}