package com.example.padroes.factory;

import com.example.padroes.model.*;
import org.springframework.stereotype.Component;

import java.util.List;

/**
 * Padrão Factory Method: Define uma interface para criar objetos,
 * mas deixa que as subclasses decidam qual classe instanciar.
 * 
 * Centraliza a criação de pedidos com valores padrão e validações.
 */
@Component
public class PedidoFactory {
    
    /**
     * Cria um pedido completo com valores padrão e cálculos
     */
    public Pedido criarPedido(Cliente cliente, List<Produto> produtos, double valorFrete) {
        Pedido pedido = new Pedido();
        pedido.setCliente(cliente);
        pedido.setProdutos(produtos);
        pedido.setValorFrete(valorFrete);
        pedido.calcularValorTotal();
        
        return pedido;
    }
    
    /**
     * Cria um pedido vazio (para construção passo a passo)
     */
    public Pedido criarPedidoVazio() {
        return new Pedido();
    }
    
    /**
     * Cria um pedido express com produto único
     */
    public Pedido criarPedidoExpress(Cliente cliente, Produto produto) {
        if (produto.getEstoque() <= 0) {
            throw new IllegalStateException("Produto sem estoque disponível");
        }
        
        Pedido pedido = new Pedido();
        pedido.setCliente(cliente);
        pedido.setProdutos(List.of(produto));
        pedido.setValorFrete(0); // Frete grátis express
        pedido.calcularValorTotal();
        
        return pedido;
    }
}