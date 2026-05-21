package com.example.padroes.service;

import com.example.padroes.singleton.ConfiguracaoLoja;
import org.springframework.stereotype.Service;

import java.util.HashMap;
import java.util.Map;

/**
 * Service que expõe a funcionalidade do Singleton ConfiguracaoLoja
 */
@Service
public class ConfiguracaoService {
    
    private final ConfiguracaoLoja configuracao;
    
    public ConfiguracaoService() {
        this.configuracao = ConfiguracaoLoja.getInstance();
    }
    
    public Map<String, Object> obterConfiguracao() {
        Map<String, Object> config = new HashMap<>();
        config.put("nomeLoja", configuracao.getNomeLoja());
        config.put("taxaServico", configuracao.getTaxaServico());
        config.put("taxaImposto", configuracao.getTaxaImposto());
        config.put("modoManutencao", configuracao.isModoManutencao());
        return config;
    }
    
    public double calcularPrecoFinal(double precoBase) {
        return configuracao.calcularPrecoFinal(precoBase);
    }
}