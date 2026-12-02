package com.example.sistema.service;

import com.example.sistema.request.EnderecoRequest;
import com.example.sistema.entity.Endereco;
import com.example.sistema.repository.EnderecoRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class EnderecoService {
    private final EnderecoRepository EnderecoRepository;

    public EnderecoService(EnderecoRepository enderecoRepository) {
        this.EnderecoRepository = enderecoRepository;
    }

    public List<Endereco> listarTodos() {
        return Endereco;
    }

    public Endereco criar(EnderecoRequest request) {
        Endereco endereco = new Endereco(request.getRua(), request.getCidade(), request.getEstado(), request.getCep());
        return EnderecoRepository.save(endereco);
    }

    public Endereco atualizar(Long id, EnderecoRequest request) {
        Endereco endereco = buscarPorId(id);
        endereco.setRua(request.getRua());
        endereco.setCidade(request.getCidade());
        endereco.setEstado(request.getEstado());
        endereco.setCep(request.getCep());
        return EnderecoRepository.save(endereco);
    }

    public Endereco buscarPorId(Long id) {
        return null;
    }

    public void deletar(Long id) {
        EnderecoRepository.delete(buscarPorId(id));
    }
}
