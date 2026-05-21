package com.example.padroes.singleton;

/**
 * Padrão Singleton: Garante que uma classe tenha apenas uma instância
 * e fornece um ponto global de acesso a ela.
 * 
 * Neste projeto, simula a configuração da loja que deve ser única
 * para toda a aplicação (taxas, nome da loja, etc.)
 */
public class ConfiguracaoLoja {
    
    private static ConfiguracaoLoja instancia;
    
    // Configurações da loja
    private String nomeLoja;
    private double taxaServico;
    private double taxaImposto;
    private boolean modoManutencao;
    
    // Construtor privado para evitar instanciação externa
    private ConfiguracaoLoja() {
        this.nomeLoja = "Loja Padrões de Projeto";
        this.taxaServico = 0.05; // 5%
        this.taxaImposto = 0.18; // 18%
        this.modoManutencao = false;
    }
    
    /**
     * Obtém a única instância da configuração (thread-safe)
     */
    public static synchronized ConfiguracaoLoja getInstance() {
        if (instancia == null) {
            instancia = new ConfiguracaoLoja();
        }
        return instancia;
    }
    
    // Getters e Setters
    public String getNomeLoja() { return nomeLoja; }
    public void setNomeLoja(String nomeLoja) { this.nomeLoja = nomeLoja; }
    
    public double getTaxaServico() { return taxaServico; }
    public void setTaxaServico(double taxaServico) { this.taxaServico = taxaServico; }
    
    public double getTaxaImposto() { return taxaImposto; }
    public void setTaxaImposto(double taxaImposto) { this.taxaImposto = taxaImposto; }
    
    public boolean isModoManutencao() { return modoManutencao; }
    public void setModoManutencao(boolean modoManutencao) { this.modoManutencao = modoManutencao; }
    
    /**
     * Calcula preço final com impostos
     */
    public double calcularPrecoFinal(double precoBase) {
        return precoBase + (precoBase * taxaImposto) + (precoBase * taxaServico);
    }
}