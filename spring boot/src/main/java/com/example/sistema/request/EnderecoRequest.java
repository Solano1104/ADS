package com.example.sistema.request;

import jakarta.validation.constraints.NotBlank;
import lombok.Getter;
import lombok.Setter;

@Setter
@Getter

public class EnderecoRequest {

    @NotBlank(message = "rua é obrigatória")
    private String rua;
    @NotBlank(message = "cidade é obrigatória")
    private String cidade;
    @NotBlank(message = "estado é obrigatória")
    private String estado;
    private String cep;

}
