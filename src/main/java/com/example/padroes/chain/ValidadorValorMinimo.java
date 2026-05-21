package com.example.padroes.chain;

import com.example.padroes.model.Pedido;
import org.springframework.stereotype.Component;

/**
 * Validação 3: Verifica se o valor do pedido atinge o mínimo necessário
 */
@Component
public class ValidadorValorMinimo extends ValidadorPedido {
    
    private static final double VALOR_MINIMO = 10.0;
    
    @Override
    protected boolean validarRegra(Pedido pedido) {
        double valorProdutos = pedido.getProdutos().stream()
                .mapToDouble(p -> p.getPreco())
                .sum();
        
        return valorProdutos >= VALOR_MINIMO;
    }
    
    @Override
    public String getMensagemErro() {
        return "Valor mínimo do pedido é de R$ " + String.format("%.2f", VALOR_MINIMO);
    }
}