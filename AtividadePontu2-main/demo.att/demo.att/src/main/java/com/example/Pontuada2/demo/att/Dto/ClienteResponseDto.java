package com.example.Pontuada2.demo.att.Dto;

public class ClienteResponseDto {

    private String nomeCliente;
    private String email;
    private String datadenascimento;

    // Construtores
    public ClienteResponseDto() {
    }

    public ClienteResponseDto(String nomeCliente, String email, String datadenascimento) {
        this.nomeCliente = nomeCliente;
        this.email = email;
        this.datadenascimento = datadenascimento;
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

    public String getDatadenascimento() {
        return datadenascimento;
    }

    public void setDatadenascimento(String datadenascimento) {
        this.datadenascimento = datadenascimento;
    }
}
