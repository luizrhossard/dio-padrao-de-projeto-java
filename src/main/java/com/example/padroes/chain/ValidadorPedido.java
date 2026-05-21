package com.example.padroes.chain;

import com.example.padroes.model.Pedido;

/**
 * Padrão Chain of Responsibility: Evita acoplar o remetente de uma
 * requisição ao seu receptor, dando a mais de um objeto a chance
 * de tratar a requisição. Encadeia os objetos receptores e passa
 * a requisição ao longo da cadeia até que um objeto a trate.
 * 
 * Handler abstrato para validação de pedidos em cadeia.
 */
public abstract class ValidadorPedido {
    
    protected ValidadorPedido proximo;
    
    /**
     * Define o próximo validador na cadeia
     */
    public ValidadorPedido setProximo(ValidadorPedido proximo) {
        this.proximo = proximo;
        return this;
    }
    
    /**
     * Método template para processar a validação
     */
    public boolean validar(Pedido pedido) {
        // Executa validação do nó atual
        if (!validarRegra(pedido)) {
            return false; // Falha na validação atual
        }
        
        // Passa para o próximo validador se existir
        if (proximo != null) {
            return proximo.validar(pedido);
        }
        
        return true; // Todos validaram com sucesso
    }
    
    /**
     * Regra específica de validação a ser implementada por cada classe concreta
     */
    protected abstract boolean validarRegra(Pedido pedido);
    
    /**
     * Retorna a mensagem de erro da validação
     */
    public abstract String getMensagemErro();
}