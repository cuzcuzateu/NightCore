package com.teste.demo.Repository;


import org.springframework.data.jpa.repository.JpaRepository;
import com.teste.demo.Model.Pizza;

public interface PizzaR extends JpaRepository<Pizza, Long> {
}