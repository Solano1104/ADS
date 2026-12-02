package com.example.sistema.entity;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import jakarta.persistence.*;

import java.util.ArrayList;
import java.util.List;

@Entity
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

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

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

    public Endereco getEndereco() {
        return endereco;
    }

    public void setEndereco(Endereco endereco) {
        this.endereco = endereco;
    }

    public Funcionario getGerente() {
        return gerente;
    }

    public void setGerente(Funcionario gerente) {
        this.gerente = gerente;
    }

    public List<Funcionario> getSubordinados() {
        return subordinados;
    }

    public void setSubordinados(List<Funcionario> subordinados) {
        this.subordinados = subordinados;
    }


}
