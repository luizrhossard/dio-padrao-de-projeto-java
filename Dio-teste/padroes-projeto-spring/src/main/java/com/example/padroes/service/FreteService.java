package com.example.padroes.service;

import com.example.padroes.strategy.FreteStrategy;
import com.example.padroes.strategy.FreteStrategyFactory;
import org.springframework.stereotype.Service;

import java.util.HashMap;
import java.util.Map;

/**
 * Service que utiliza o padrão Strategy via FreteStrategyFactory
 */
@Service
public class FreteService {
    
    private final FreteStrategyFactory freteStrategyFactory;
    
    public FreteService(FreteStrategyFactory freteStrategyFactory) {
        this.freteStrategyFactory = freteStrategyFactory;
    }
    
    public Map<String, Object> calcularFrete(String tipo, double peso) {
        FreteStrategy estrategia = freteStrategyFactory.obterEstrategia(tipo);
        double valor = estrategia.calcularFrete(peso);
        
        Map<String, Object> resultado = new HashMap<>();
        resultado.put("tipo", estrategia.getTipo());
        resultado.put("peso", peso + " kg");
        resultado.put("valorFrete", valor);
        resultado.put("prazoDias", estrategia.getPrazoEntrega());
        
        return resultado;
    }
    
    public Map<String, Object> compararFretes(double peso) {
        String[] tipos = {"SEDEX", "PAC", "RETIRADA"};
        Map<String, Double> comparativo = new HashMap<>();
        
        for (String tipo : tipos) {
            FreteStrategy estrategia = freteStrategyFactory.obterEstrategia(tipo);
            comparativo.put(tipo, estrategia.calcularFrete(peso));
        }
        
        Map<String, Object> resultado = new HashMap<>();
        resultado.put("peso", peso + " kg");
        resultado.put("opcoes", comparativo);
        
        return resultado;
    }
}