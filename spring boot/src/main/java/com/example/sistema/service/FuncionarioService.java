package com.example.sistema.service;

import com.example.sistema.request.FuncionarioRequest;
import com.example.sistema.entity.Endereco;
import com.example.sistema.entity.Funcionario;
import com.example.sistema.repository.EnderecoRepository;
import com.example.sistema.repository.FuncionarioRepository;
import org.springframework.stereotype.Service;
import java.util.List;

@Service

public class FuncionarioService {

    private final FuncionarioRepository funcionarioRepository;
    private final EnderecoRepository enderecoRepository;

    public FuncionarioService(FuncionarioRepository funcionarioRepository, EnderecoRepository enderecoRepository) {
        this.funcionarioRepository = funcionarioRepository;
        this.enderecoRepository = enderecoRepository;
    }

    public List<Funcionario> listarTodos() {
        return funcionarioRepository.findAll();
    }

    public Funcionario criar(FuncionarioRequest request) {
        Funcionario funcionario = new Funcionario(request.getNome(), request.getCargo());
        vincularRelacionamentos(funcionario, request);
        return funcionarioRepository.save(funcionario);
    }


    public Funcionario atualizar(Long id, FuncionarioRequest request) {
        Funcionario funcionario = buscarPorId(id);
        funcionario.setNome(request.getNome());
        funcionario.setCargo(request.getCargo());
        vincularRelacionamentos(funcionario, request);
        return funcionarioRepository.save(funcionario);
    }

    public void deletar(Long id) {
        funcionarioRepository.delete(buscarPorId(id));
    }

    public Funcionario buscarPorId(Long id) {
        return null;
    }

    private void vincularRelacionamentos(Funcionario funcionario, FuncionarioRequest request) {
        if (request.getEnderecoId() != null) {
            Endereco endereco = enderecoRepository.findById(request.getEnderecoId())
                    .orElseThrow(() -> new RuntimeException("Endereço não encontrado com id: " + request.getEnderecoId()));
            funcionario.setEndereco(endereco);
        }

        if (request.getGerenteId() != null) {
            Funcionario gerente = funcionarioRepository.findById(request.getGerenteId())
                    .orElseThrow(() -> new RuntimeException("Gerente não encontrado com id: " + request.getGerenteId()));
            funcionario.setGerente(gerente);
        } else {
            funcionario.setGerente(null);
        }
    }
}