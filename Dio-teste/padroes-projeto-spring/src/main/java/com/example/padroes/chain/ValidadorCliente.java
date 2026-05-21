package com.example.padroes.chain;

import com.example.padroes.model.Pedido;
import org.springframework.stereotype.Component;

/**
 * Validação 1: Verifica se o cliente está associado ao pedido
 */
@Component
public class ValidadorCliente extends ValidadorPedido {
    
    @Override
    protected boolean validarRegra(Pedido pedido) {
        return pedido.getCliente() != null 
               && pedido.getCliente().getNome() != null 
               && !pedido.getCliente().getNome().isBlank();
    }
    
    @Override
    public String getMensagemErro() {
        return "Cliente inválido ou não informado";
    }
}