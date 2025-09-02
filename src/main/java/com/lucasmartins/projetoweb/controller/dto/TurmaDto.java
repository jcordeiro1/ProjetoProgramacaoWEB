package com.lucasmartins.projetoweb.controller.dto;

import jakarta.validation.constraints.NotBlank;

public class TurmaDto {

    private int id;

    @NotBlank(message = "O nome da turma não pode ser vazio.")
    private String nome;

    @NotBlank(message = "O curso não pode ser vazio.")
    private String curso;

    @NotBlank(message = "O período não pode ser vazio.")
    private String periodo;

    // Getters e Setters
    public int getId() { return id; }
    public void setId(int id) { this.id = id; }
    public String getNome() { return nome; }
    public void setNome(String nome) { this.nome = nome; }
    public String getCurso() { return curso; }
    public void setCurso(String curso) { this.curso = curso; }
    public String getPeriodo() { return periodo; }
    public void setPeriodo(String periodo) { this.periodo = periodo; }
}