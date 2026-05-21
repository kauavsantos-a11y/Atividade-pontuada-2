package com.example.Pontuada2.demo.att.Dto;

import jakarta.validation.constraints.NotBlank;

public class FuncionarioRequestDto {

    @NotBlank(message = "Informe seu nome")
    private String nomeFuncionario;

    @NotBlank(message = "Informe seu salario")
    private String salario;

    @NotBlank(message = "Informe seu setor")
    private String setor;

    // Construtores
    public FuncionarioRequestDto() {
    }

    public FuncionarioRequestDto(String nomeFuncionario, String salario, String setor) {
        this.nomeFuncionario = nomeFuncionario;
        this.salario = salario;
        this.setor = setor;
    }

    // Getters e Setters
    public String getNomeFuncionario() {
        return nomeFuncionario;
    }

    public void setNomeFuncionario(String nomeFuncionario) {
        this.nomeFuncionario = nomeFuncionario;
    }

    public String getSalario() {
        return salario;
    }

    public void setSalario(String salario) {
        this.salario = salario;
    }

    public String getSetor() {
        return setor;
    }

    public void setSetor(String setor) {
        this.setor = setor;
    }
}
