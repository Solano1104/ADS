package com.example.sistema.controller;

import com.example.sistema.request.EnderecoRequest;
import com.example.sistema.entity.Endereco;
import com.example.sistema.service.EnderecoService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/enderecos")
public class EnderecoController {

    private final EnderecoService enderecoService;

    public EnderecoController(EnderecoService enderecoService) {
        this.enderecoService = enderecoService;
    }

    @GetMapping
    public List<Endereco> listar() {
        return enderecoService.listarTodos();
    }

    @GetMapping("/{id}")
    public Endereco buscar(@PathVariable Long id) {
        return enderecoService.buscarPorId(id);
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public Endereco criar(@Valid @RequestBody EnderecoRequest request) {
        return enderecoService.criar(request);
    }

    @PutMapping("/{id}")
    public Endereco atualizar(@PathVariable Long id, @Valid @RequestBody EnderecoRequest request) {
        return enderecoService.atualizar(id, request);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void deletar(@PathVariable Long id) {
        enderecoService.deletar(id);
    }
}