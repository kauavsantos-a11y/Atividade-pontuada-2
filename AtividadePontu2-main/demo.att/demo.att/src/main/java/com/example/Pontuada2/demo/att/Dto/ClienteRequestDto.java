package com.example.Pontuada2.demo.att.Dto;

import jakarta.validation.constraints.NotBlank;

public class ClienteRequestDto {

    @NotBlank(message = "Informe seu nome")
    private String nomeCliente;

    @NotBlank(message = "Informe seu email")
    private String email;

    @NotBlank(message = "Informe seu cpf")
    private String cpf;

    // Construtores
    public ClienteRequestDto() {
    }

    public ClienteRequestDto(String nomeCliente, String email, String cpf) {
        this.nomeCliente = nomeCliente;
        this.email = email;
        this.cpf = cpf;
    }

    // Getters e Setters
    public String getNomeCliente() {
        return nomeCliente;
    }

    public void setNomeCliente(String nomeCliente) {
        this.nomeCliente = nomeCliente;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getCpf() {
        return cpf;
    }

    public void setCpf(String cpf) {
        this.cpf = cpf;
    }
}
