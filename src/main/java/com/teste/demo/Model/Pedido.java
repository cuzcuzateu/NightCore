package com.teste.demo.Model;

import java.time.LocalDateTime;

import org.apache.tomcat.util.bcel.Const;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToMany;

@Entity
public class Pedido {
    @Id
    //@GeneratedValue(strategy = SEQUENCE, generator = "CUST_SEQ")
    private Long Id_Pedido;
    private int quantidade;
    private LocalDateTime data_pedido;

    @ManyToOne
    @JoinColumn(name = " ID_cliente_fk")
    private Cliente cliente;

    
    @ManyToOne
    @JoinColumn(name = "id_entregador_fk")
    private Entregador entregador;

    

    @ManyToOne
    @JoinColumn(name = "id_endereço_fk")
    private Endereco endereco;

  

    @ManyToOne
    @JoinColumn(name = "id_pizza_fk")
    private Pizza pizza;



    public Long getId_Pedido() {
        return Id_Pedido;
    }



    public void setId_Pedido(Long id_Pedido) {
        Id_Pedido = id_Pedido;
    }



    public int getQuantidade() {
        return quantidade;
    }



    public void setQuantidade(int quantidade) {
        this.quantidade = quantidade;
    }



    public LocalDateTime getData_pedido() {
        return data_pedido;
    }



    public void setData_pedido(LocalDateTime data_pedido) {
        this.data_pedido = data_pedido;
    }



    public Cliente getCliente() {
        return cliente;
    }



    public void setCliente(Cliente cliente) {
        this.cliente = cliente;
    }



    public Entregador getEntregador() {
        return entregador;
    }



    public void setEntregador(Entregador entregador) {
        this.entregador = entregador;
    }



    public Endereco getEndereco() {
        return endereco;
    }



    public void setEndereco(Endereco endereco) {
        this.endereco = endereco;
    }



    public Pizza getPizza() {
        return pizza;
    }



    public void setPizza(Pizza pizza) {
        this.pizza = pizza;
    }




    
}

