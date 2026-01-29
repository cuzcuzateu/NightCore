package com.teste.demo.Controller;

import com.teste.demo.Model.Pizza;
import com.teste.demo.Service.PizzaService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/pizzas")
public class PizzaC {
    private final PizzaService service;

    public PizzaC(PizzaService service) { this.service = service; }

    @GetMapping
    public List<Pizza> listar() { return service.listarTodas(); }

    @GetMapping("/{id}")
    public ResponseEntity<Pizza> buscar(@PathVariable Long id) { return ResponseEntity.ok(service.buscarPorId(id)); }

    @PostMapping
    public Pizza criar(@RequestBody Pizza pizza) { return service.salvar(pizza); }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deletar(@PathVariable Long id) {
        service.deletar(id);
        return ResponseEntity.noContent().build();
    }
}