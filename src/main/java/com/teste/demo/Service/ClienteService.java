package com.teste.demo.Service;

import com.teste.demo.Model.Cliente;
import com.teste.demo.Repository.ClienteRepository;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class ClienteService {
    private final ClienteRepository repository;

    public ClienteService(ClienteRepository repository) {
        this.repository = repository;
    }

    public List<Cliente> listarTodos() { return repository.findAll(); }
    public Cliente buscarPorId(Long id) { return repository.findById(id).orElseThrow(() -> new RuntimeException("Cliente não encontrado")); }
    public Cliente salvar(Cliente cliente) { return repository.save(cliente); }
    public void deletar(Long id) { repository.deleteById(id); }
}