package com.teste.demo.Repository;


import org.springframework.data.jpa.repository.JpaRepository;
import com.teste.demo.Model.Cliente;

public interface ClienteRepository extends JpaRepository<Cliente, Long> {
}