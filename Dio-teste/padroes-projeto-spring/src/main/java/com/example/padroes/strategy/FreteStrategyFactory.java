package com.example.padroes.strategy;

import org.springframework.stereotype.Component;

import java.util.HashMap;
import java.util.Map;

/**
 * Factory para obter a estratégia de frete correta.
 * Implementa o padrão Strategy com um mapa de estratégias.
 */
@Component
public class FreteStrategyFactory {
    
    private final Map<String, FreteStrategy> estrategias;
    
    public FreteStrategyFactory(FreteSedex freteSedex, FretePac fretePac, FreteRetirada freteRetirada) {
        this.estrategias = new HashMap<>();
        this.estrategias.put(freteSedex.getTipo(), freteSedex);
        this.estrategias.put(fretePac.getTipo(), fretePac);
        this.estrategias.put(freteRetirada.getTipo(), freteRetirada);
    }
    
    /**
     * Obtém a estratégia pelo tipo
     */
    public FreteStrategy obterEstrategia(String tipo) {
        FreteStrategy estrategia = estrategias.get(tipo.toUpperCase());
        if (estrategia == null) {
            throw new IllegalArgumentException("Tipo de frete não suportado: " + tipo);
        }
        return estrategia;
    }
    
    /**
     * Verifica se o tipo de frete é suportado
     */
    public boolean existeEstrategia(String tipo) {
        return estrategias.containsKey(tipo.toUpperCase());
    }
}