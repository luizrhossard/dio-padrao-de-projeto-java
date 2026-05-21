package com.example.padroes.strategy;

import org.springframework.stereotype.Component;

/**
 * Estratégia concreta: Frete PAC
 * Econômico e mais lento
 */
@Component
public class FretePac implements FreteStrategy {
    
    private static final double TAXA_BASE = 15.0;
    private static final double TAXA_POR_KG = 5.0;
    private static final int PRAZO_DIAS = 7; // dias úteis
    
    @Override
    public double calcularFrete(double peso) {
        return TAXA_BASE + (peso * TAXA_POR_KG);
    }
    
    @Override
    public String getTipo() {
        return "PAC";
    }
    
    @Override
    public int getPrazoEntrega() {
        return PRAZO_DIAS;
    }
}