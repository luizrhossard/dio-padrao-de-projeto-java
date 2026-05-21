package com.example.padroes.strategy;

import org.springframework.stereotype.Component;

/**
 * Estratégia concreta: Frete SEDEX
 * Rápido e mais caro
 */
@Component
public class FreteSedex implements FreteStrategy {
    
    private static final double TAXA_BASE = 25.0;
    private static final double TAXA_POR_KG = 8.0;
    private static final int PRAZO_DIAS = 3; // dias úteis
    
    @Override
    public double calcularFrete(double peso) {
        return TAXA_BASE + (peso * TAXA_POR_KG);
    }
    
    @Override
    public String getTipo() {
        return "SEDEX";
    }
    
    @Override
    public int getPrazoEntrega() {
        return PRAZO_DIAS;
    }
}