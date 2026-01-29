package com.teste.demo.Controller;

import java.util.List;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.teste.demo.Model.Entregador;
import com.teste.demo.Service.EntregadorService;

@RestController
@RequestMapping("/api/entregadores")
public class EntregadorC {
    private final EntregadorService service;
    public EntregadorC(EntregadorService service) { this.service = service; }

    @GetMapping
    public List<Entregador> listar() { return service.listarTodos(); }

    @PostMapping
    public Entregador criar(@RequestBody Entregador entregador) { return service.salvar(entregador); }
}