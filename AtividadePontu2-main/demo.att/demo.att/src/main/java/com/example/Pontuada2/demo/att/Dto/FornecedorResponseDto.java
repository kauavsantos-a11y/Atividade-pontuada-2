package com.example.Pontuada2.demo.att.Dto;

public class FornecedorResponseDto {

    private String nomeFornecedor;
    private String email;
    private String cnpj;

    // Construtores
    public FornecedorResponseDto() {
    }

    public FornecedorResponseDto(String nomeFornecedor, String email, String cnpj) {
        this.nomeFornecedor = nomeFornecedor;
        this.email = email;
        this.cnpj = cnpj;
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

    public String getCnpj() {
        return cnpj;
    }

    public void setCnpj(String cnpj) {
        this.cnpj = cnpj;
    }
}
