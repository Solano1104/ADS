package com.example.sistema.request;

import jakarta.validation.constraints.NotBlank;

public class EnderecoRequest {

    @NotBlank(message = "rua é obrigatória")
    private String rua;
    @NotBlank(message = "cidade é obrigatória")
    private String cidade;
    @NotBlank(message = "estado é obrigatória")
    private String estado;
    @NotBlank(message = "cep é obrigatória")
    private String cep;

    public String getRua() { return rua; }
    public void setRua(String rua) { this.rua = rua; }

    public String getCidade() {
        return cidade;
    }

    public void setCidade(String cidade) {
        this.cidade = cidade;
    }

    public String getCep() {
        return cep;
    }

    public void setCep(String cep) {
        this.cep = cep;
    }

    public String getEstado() {
        return estado;
    }

    public void setEstado(String estado) {
        this.estado = estado;
    }
}
