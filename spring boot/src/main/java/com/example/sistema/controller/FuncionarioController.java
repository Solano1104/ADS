package com.example.sistema.controller;

import com.example.sistema.entity.Endereco;
import com.example.sistema.request.FuncionarioRequest;
import com.example.sistema.entity.Funcionario;
import com.example.sistema.service.FuncionarioService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/funcionarios")
public class FuncionarioController {

    private final FuncionarioService funcionarioService;

    public FuncionarioController(FuncionarioService funcionarioService) {
        this.funcionarioService = funcionarioService;
    }

    @GetMapping
    public List<Endereco> listar() { return funcionarioService.listarTodos(); }

    @GetMapping("/{id}")
    public Funcionario buscar(@PathVariable Long id) { return funcionarioService.buscarPorId(id); }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public Funcionario criar(@Valid @RequestBody FuncionarioRequest request) { return funcionarioService.criar(request); }

    @PutMapping("/{id}")
    public Funcionario atualizar(@PathVariable Long id, @Valid @RequestBody FuncionarioRequest request) {
        return funcionarioService.atualizar(id, request);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void deletar(@PathVariable Long id) { funcionarioService.deletar(id); }
}