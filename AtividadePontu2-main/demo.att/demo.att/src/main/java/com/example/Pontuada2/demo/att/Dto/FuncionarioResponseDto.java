package com.example.Pontuada2.demo.att.Dto;

public class FuncionarioResponseDto {

    private String cpf;
    private String setor;
    private String salario;

    // Construtores
    public FuncionarioResponseDto() {
    }

    public FuncionarioResponseDto(String cpf, String setor, String salario) {
        this.cpf = cpf;
        this.setor = setor;
        this.salario = salario;
    }

    // Getters e Setters
    public String getCpf() {
        return cpf;
    }

    public void setCpf(String cpf) {
        this.cpf = cpf;
    }

    public String getSetor() {
        return setor;
    }

    public void setSetor(String setor) {
        this.setor = setor;
    }

    public String getSalario() {
        return salario;
    }

    public void setSalario(String salario) {
        this.salario = salario;
    }
}
