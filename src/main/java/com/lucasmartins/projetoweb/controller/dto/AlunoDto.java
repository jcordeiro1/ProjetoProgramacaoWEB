package com.lucasmartins.projetoweb.controller.dto;

import jakarta.validation.constraints.NotBlank;

public class AlunoDto {

    private int id;

    @NotBlank(message = "O nome do aluno não pode ser vazio.")
    private String nome;

    // Getters/Setters
    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public String getNome() { return nome; }
    public void setNome(String nome) { this.nome = nome; }
}
