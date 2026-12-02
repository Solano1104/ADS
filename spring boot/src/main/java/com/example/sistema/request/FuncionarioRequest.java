package com.example.sistema.request;

import jakarta.validation.constraints.NotBlank;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter

public class FuncionarioRequest {

    @NotBlank(message = "nome é obrigatória")
    private String nome;
    @NotBlank(message = "cargo é obrigatória")
    private String cargo;

}
