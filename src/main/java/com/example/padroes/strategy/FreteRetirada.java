package com.example.padroes.strategy;

import org.springframework.stereotype.Component;

/**
 * Estratégia concreta: Retirada na Loja
 * Gratuito, cliente busca
 */
@Component
public class FreteRetirada implements FreteStrategy {
    
    private static final double VALOR_FRETE = 0.0;
    private static final int PRAZO_DIAS = 1; // dias úteis
    
    @Override
    public double calcularFrete(double peso) {
        return VALOR_FRETE;
    }
    
    @Override
    public String getTipo() {
        return "RETIRADA";
    }
    
    @Override
    public int getPrazoEntrega() {
        return PRAZO_DIAS;
    }
}