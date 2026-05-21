package com.example.padroes.facade;

import com.example.padroes.model.Endereco;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import java.util.Map;

/**
 * Padrão Facade: Fornece uma interface simplificada para um conjunto
 * de interfaces em um subsistema. Facade define uma interface de nível
 * mais alto que torna o subsistema mais fácil de usar.
 * 
 * Aqui, simplificamos a integração com a API ViaCEP, ocultando a
 * complexidade das requisições HTTP e parsing JSON.
 */
@Service
public class ViaCepFacade {
    
    private static final String VIA_CEP_URL = "https://viacep.com.br/ws/%s/json/";
    private final RestTemplate restTemplate;
    
    public ViaCepFacade(RestTemplate restTemplate) {
        this.restTemplate = restTemplate;
    }
    
    /**
     * Busca endereço pelo CEP de forma simplificada
     * @param cep CEP no formato 00000000 ou 00000-000
     * @return Endereco mapeado
     */
    public Endereco buscarEndereco(String cep) {
        // Remove traços e valida
        String cepLimpo = cep.replace("-", "").trim();
        if (cepLimpo.length() != 8 || !cepLimpo.matches("\\d{8}")) {
            throw new IllegalArgumentException("CEP inválido: " + cep);
        }
        
        String url = String.format(VIA_CEP_URL, cepLimpo);
        
        try {
            ResponseEntity<Map> resposta = restTemplate.getForEntity(url, Map.class);
            
            if (resposta.getStatusCode().is2xxSuccessful() && resposta.getBody() != null) {
                Map<String, Object> dados = resposta.getBody();
                
                // Verifica se o CEP foi encontrado
                if (dados.containsKey("erro")) {
                    throw new RuntimeException("CEP não encontrado: " + cep);
                }
                
                return mapearEndereco(dados);
            }
            
            throw new RuntimeException("Erro ao consultar CEP: " + cep);
            
        } catch (Exception e) {
            throw new RuntimeException("Falha na consulta do CEP: " + e.getMessage(), e);
        }
    }
    
    private Endereco mapearEndereco(Map<String, Object> dados) {
        Endereco endereco = new Endereco();
        endereco.setCep((String) dados.get("cep"));
        endereco.setLogradouro((String) dados.get("logradouro"));
        endereco.setComplemento((String) dados.get("complemento"));
        endereco.setBairro((String) dados.get("bairro"));
        endereco.setLocalidade((String) dados.get("localidade"));
        endereco.setUf((String) dados.get("uf"));
        endereco.setNumero("S/N"); // Número não vem da API
        
        return endereco;
    }
}