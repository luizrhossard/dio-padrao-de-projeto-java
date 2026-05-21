package com.example.padroes.chain;

import com.example.padroes.model.Pedido;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

/**
 * Orquestrador da cadeia de validação (Chain of Responsibility).
 * Monta e executa a cadeia de validadores.
 */
@Service
public class CadeiaValidacaoPedido {
    
    private final List<ValidadorPedido> validadores;
    
    public CadeiaValidacaoPedido(ValidadorCliente validadorCliente,
                                 ValidadorEstoque validadorEstoque,
                                 ValidadorValorMinimo validadorValorMinimo,
                                 ValidadorLimiteItens validadorLimiteItens) {
        
        // Monta a cadeia de validações na ordem desejada
        this.validadores = new ArrayList<>();
        
        // Encadeia os validadores
        validadorCliente.setProximo(validadorEstoque)
                       .setProximo(validadorValorMinimo)
                       .setProximo(validadorLimiteItens);
        
        this.validadores.add(validadorCliente);
    }
    
    /**
     * Executa a cadeia de validação
     * @return lista vazia se válido, ou lista de erros
     */
    public List<String> validar(Pedido pedido) {
        List<String> erros = new ArrayList<>();
        
        for (ValidadorPedido validador : validadores) {
            // A cadeia já encadeia os próximos internamente
            if (!validador.validar(pedido)) {
                erros.add(validador.getMensagemErro());
            }
        }
        
        return erros;
    }
    
    /**
     * Verifica se o pedido é válido (sem erros)
     */
    public boolean isValido(Pedido pedido) {
        return validar(pedido).isEmpty();
    }
}