package com.teste.demo.Controller;

import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.teste.demo.Model.Cliente;
import com.teste.demo.Service.ClienteService;

@RestController
@RequestMapping("/api/clientes")
public class ClienteC {
    private final ClienteService service;
    public ClienteC(ClienteService service) { this.service = service; }

    @GetMapping
    public List<Cliente> listar() { return service.listarTodos(); }

    @PostMapping
    public Cliente criar(@RequestBody Cliente cliente) { return service.salvar(cliente); }

    @GetMapping("/{id}")
    public ResponseEntity<Cliente> buscar(@PathVariable Long id) { return ResponseEntity.ok(service.buscarPorId(id)); }
}