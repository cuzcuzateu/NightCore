package com.teste.demo.Controller;


import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import com.teste.demo.Model.Pagamento;
import com.teste.demo.Service.PagamentoService;

@RestController
@RequestMapping("/api/pedidos")
public class PedidoC {

    // CERTIFIQUE-SE de que o service aqui é o PedidoService
    private final PagamentoService service; 

    public PedidoC(PagamentoService service) {
        this.service = service;
    }

@PostMapping
public Pagamento criar(@RequestBody Pagamento pagamento) { // O retorno deve ser Pagamento
    return service.salvar(pagamento);

    }

}