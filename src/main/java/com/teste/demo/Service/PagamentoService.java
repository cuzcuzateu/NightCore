package com.teste.demo.Service;

import com.teste.demo.Model.Pagamento;
import com.teste.demo.Repository.PagamentoR;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class PagamentoService {
    private final PagamentoR repository;

    public PagamentoService(PagamentoR repository) {
        this.repository = repository;
    }

    public List<Pagamento> listarTodos() { return repository.findAll(); }
    public Pagamento buscarPorId(Long id) { return repository.findById(id).orElseThrow(() -> new RuntimeException("Pagamento não encontrado")); }
    public Pagamento salvar(Pagamento pagamento) { return repository.save(pagamento); }
    public void deletar(Long id) { repository.deleteById(id); }
}