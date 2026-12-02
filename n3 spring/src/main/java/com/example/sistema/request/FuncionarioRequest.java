package com.example.sistema.request;

import jakarta.validation.constraints.NotBlank;

public class FuncionarioRequest {

    @NotBlank(message = "nome é obrigatória")
    private String nome;
    @NotBlank(message = "cargo é obrigatória")
    private String cargo;

    private Long enderecoId;
    private Long gerenteId;

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public String getCargo() {
        return cargo;
    }

    public void setCargo(String cargo) {
        this.cargo = cargo;
    }

    public Long getEnderecoId() {
        return enderecoId;
    }

    public void setEnderecoId(Long enderecoId) {
        this.enderecoId = enderecoId;
    }

    public Long getGerenteId() {
        return gerenteId;
    }

    public void setGerenteId(Long gerenteId) {
        this.gerenteId = gerenteId;
    }
}
