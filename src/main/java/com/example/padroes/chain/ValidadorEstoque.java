package com.example.padroes.chain;

import com.example.padroes.model.Pedido;
import com.example.padroes.model.Produto;
import org.springframework.stereotype.Component;

/**
 * Validação 2: Verifica se há estoque suficiente para todos os produtos
 */
@Component
public class ValidadorEstoque extends ValidadorPedido {
    
    @Override
    protected boolean validarRegra(Pedido pedido) {
        if (pedido.getProdutos() == null || pedido.getProdutos().isEmpty()) {
            return false;
        }
        
        for (Produto produto : pedido.getProdutos()) {
            if (produto.getEstoque() <= 0) {
                return false;
            }
        }
        
        return true;
    }
    
    @Override
    public String getMensagemErro() {
        return "Um ou mais produtos estão sem estoque";
    }
}