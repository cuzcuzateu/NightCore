package com.teste.demo.Service;

import com.teste.demo.Model.Entregador;
import com.teste.demo.Repository.EntregadorR;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class EntregadorService {
    private final EntregadorR repository;

    public EntregadorService(EntregadorR repository) {
        this.repository = repository;
    }

    public List<Entregador> listarTodos() { return repository.findAll(); }
    public Entregador buscarPorId(Long id) { return repository.findById(id).orElseThrow(() -> new RuntimeException("Entregador não encontrado")); }
    public Entregador salvar(Entregador entregador) { return repository.save(entregador); }
    public void deletar(Long id) { repository.deleteById(id); }
}