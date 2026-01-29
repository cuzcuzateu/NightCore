package com.teste.demo.Repository;

import com.teste.demo.Model.Cliente;
import com.teste.demo.Model.Endereco;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface EnderecoR extends JpaRepository<Cliente, Long> {

    Endereco save(Endereco endereco);
}