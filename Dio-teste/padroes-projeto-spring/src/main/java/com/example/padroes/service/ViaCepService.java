package com.example.padroes.service;

import com.example.padroes.facade.ViaCepFacade;
import com.example.padroes.model.Endereco;
import org.springframework.stereotype.Service;

/**
 * Service que abstrai a Facade ViaCep
 */
@Service
public class ViaCepService {
    
    private final ViaCepFacade viaCepFacade;
    
    public ViaCepService(ViaCepFacade viaCepFacade) {
        this.viaCepFacade = viaCepFacade;
    }
    
    public Endereco buscarEndereco(String cep) {
        return viaCepFacade.buscarEndereco(cep);
    }
}