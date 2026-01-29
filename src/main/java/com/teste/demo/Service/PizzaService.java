package com.teste.demo.Service;

import com.teste.demo.Model.Pizza;
import com.teste.demo.Repository.PizzaR;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class PizzaService {

    private final PizzaR repository;

    // Injeção de dependência por construtor
    public PizzaService(PizzaR repository) {
        this.repository = repository;
    }

    public List<Pizza> listarTodas() {
        return repository.findAll();
    }

    public Pizza buscarPorId(Long id) {
        return repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Pizza não encontrada com o ID: " + id));
    }

    public Pizza salvar(Pizza pizza) {
        return repository.save(pizza);
    }

    public void deletar(Long id) {
        if (!repository.existsById(id)) {
            throw new RuntimeException("Não é possível deletar: Pizza não existe.");
        }
        repository.deleteById(id);
    }

    // Método extra para atualizar dados da pizza
    public Pizza atualizar(Long id, Pizza pizzaAtualizada) {
        Pizza pizzaExistente = buscarPorId(id);
        pizzaExistente.setNome(pizzaAtualizada.getNome());
        pizzaExistente.setPreco(pizzaAtualizada.getPreco());
        // Se adicionou o campo descricao na Model:
        // pizzaExistente.setDescricao(pizzaAtualizada.getDescricao()); 
        
        return repository.save(pizzaExistente);
    }
}