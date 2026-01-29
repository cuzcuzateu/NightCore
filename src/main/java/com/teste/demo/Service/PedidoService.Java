package com.teste.demo.Service;

import com.teste.demo.Model.Pedido;
import com.teste.demo.Repository.PedidoRepository;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class PedidoService {
    private final PedidoRepository repository;

    public PedidoService(PedidoRepository repository) {
        this.repository = repository;
    }

    public List<Pedido> listarTodos() { return repository.findAll(); }
    public Pedido buscarPorId(Long id) { return repository.findById(id).orElseThrow(() -> new RuntimeException("Pedido não encontrado")); }
    public Pedido salvar(Pedido pedido) { return repository.save(pedido); }
    public void deletar(Long id) { repository.deleteById(id); }
}