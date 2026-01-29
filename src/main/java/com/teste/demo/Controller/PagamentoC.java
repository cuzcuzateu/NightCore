package com.teste.demo.Controller;

import java.util.List;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.teste.demo.Model.Pagamento;
import com.teste.demo.Service.PagamentoService;

@RestController
@RequestMapping("/api/pagamentos")
public class PagamentoC {
    private final PagamentoService service;
    public PagamentoC(PagamentoService service) { this.service = service; }

    @GetMapping
    public List<Pagamento> listar() { return service.listarTodos(); }

    @PostMapping
public Pagamento criar(@RequestBody Pagamento pagamento) { 
    // Certifique-se de que o tipo de retorno é Pagamento e não Pedido
    return service.salvar(pagamento); 
}
}