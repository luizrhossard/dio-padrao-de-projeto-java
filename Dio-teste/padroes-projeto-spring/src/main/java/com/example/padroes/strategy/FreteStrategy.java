package com.example.padroes.strategy;

/**
 * Padrão Strategy: Define uma família de algoritmos, encapsula cada um
 * deles e os torna intercambiáveis. Strategy permite que o algoritmo
 * varie independentemente dos clientes que o utilizam.
 * 
 * Interface para diferentes estratégias de cálculo de frete.
 */
public interface FreteStrategy {
    
    /**
     * Calcula o valor do frete baseado no peso
     * @param peso peso do pacote em kg
     * @return valor calculado do frete
     */
    double calcularFrete(double peso);
    
    /**
     * Retorna o nome da estratégia (ex: SEDEX, PAC)
     * @return identificador da estratégia
     */
    String getTipo();
    
    /**
     * Retorna o prazo estimado de entrega em dias
     * @return número de dias úteis
     */
    int getPrazoEntrega();
}