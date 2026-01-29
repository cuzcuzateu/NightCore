package com.teste.demo.Controller;

import java.util.List;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.teste.demo.Model.Cliente;
import com.teste.demo.Model.Endereco;
import com.teste.demo.Service.EnderecoService;

@RestController
@RequestMapping("/api/enderecos")
public class EnderecoC {
    private final EnderecoService service;
    public EnderecoC(EnderecoService service) { this.service = service; }

    @GetMapping
    public List<Cliente> listar() { return service.listarTodos(); }

    @PostMapping
    public Endereco criar(@RequestBody Endereco endereco) { return service.salvar(endereco); }
}