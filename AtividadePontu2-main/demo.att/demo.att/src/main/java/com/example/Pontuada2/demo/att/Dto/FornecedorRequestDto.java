package com.example.Pontuada2.demo.att.Dto;

import jakarta.validation.constraints.NotBlank;

public class FornecedorRequestDto {

    @NotBlank(message = "Informe seu nome")
    private String nomeFornecedor;

    @NotBlank(message = "Informe seu email")
    private String email;

    @NotBlank(message = "Informe seu telefone")
    private String telefone;

    // Construtores
    public FornecedorRequestDto() {
    }

    public FornecedorRequestDto(String nomeFornecedor, String email, String telefone) {
        this.nomeFornecedor = nomeFornecedor;
        this.email = email;
        this.telefone = telefone;
    }

    // Getters e Setters
    public String getNomeFornecedor() {
        return nomeFornecedor;
    }

    public void setNomeFornecedor(String nomeFornecedor) {
        this.nomeFornecedor = nomeFornecedor;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getTelefone() {
        return telefone;
    }

    public void setTelefone(String telefone) {
        this.telefone = telefone;
    }
}
