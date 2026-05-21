package com.example.padroes.chain;

import com.example.padroes.model.Pedido;
import org.springframework.stereotype.Component;

/**
 * Validação 4: Verifica se o número de itens não excede o limite
 */
@Component
public class ValidadorLimiteItens extends ValidadorPedido {
    
    private static final int MAX_ITENS = 10;
    
    @Override
    protected boolean validarRegra(Pedido pedido) {
        return pedido.getProdutos() != null 
               && pedido.getProdutos().size() <= MAX_ITENS;
    }
    
    @Override
    public String getMensagemErro() {
        return "Limite máximo de " + MAX_ITENS + " itens por pedido excedido";
    }
}