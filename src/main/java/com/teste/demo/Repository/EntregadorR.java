package com.teste.demo.Repository;

import com.teste.demo.Model.Entregador;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface EntregadorR extends JpaRepository<Entregador, Long> {
}