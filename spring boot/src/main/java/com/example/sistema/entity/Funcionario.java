package com.example.sistema.entity;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.util.ArrayList;
import java.util.List;

@Entity
@Getter
@Setter

@Table(name = "funcionario")
public class Funcionario {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String nome;
    private String cargo;

    @OneToOne(cascade = CascadeType.ALL)
    @JoinColumn(name = "endereço_id", referencedColumnName = "id", unique = true)
    private Endereco endereco;

    @ManyToOne
    @JoinColumn(name = "gerente_id", referencedColumnName = "id")
    @JsonIgnoreProperties({"subordinados", "endereco"})
    private Funcionario gerente;

    @JsonIgnore
    @OneToMany(mappedBy = "gerente")
    private List<Funcionario> subordinados = new ArrayList<>();

    public Funcionario() {
    }

    public Funcionario(String nome, String cargo) {
        this.nome = nome;
        this.cargo = cargo;
    }


}
