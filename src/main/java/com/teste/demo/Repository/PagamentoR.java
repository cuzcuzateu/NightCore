package com.teste.demo.Repository;

import com.teste.demo.Model.Pagamento;
import com.teste.demo.Model.Pedido;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface PagamentoR extends JpaRepository<Pagamento, Long> {

    Pedido save(Pedido pedido);
}
