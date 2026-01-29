package com.teste.demo.Service;

import com.teste.demo.Model.Cliente;
import com.teste.demo.Model.Endereco;
import com.teste.demo.Repository.EnderecoR;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class EnderecoService {
    private final EnderecoR repository;

    public EnderecoService(EnderecoR repository) {
        this.repository = repository;
    }

    public List<Cliente> listarTodos() { return repository.findAll(); }
    public Cliente buscarPorId(Long id) { return repository.findById(id).orElseThrow(() -> new RuntimeException("Endereço não encontrado")); }
    public Endereco salvar(Endereco endereco) { return repository.save(endereco); }
    public void deletar(Long id) { repository.deleteById(id); }
}