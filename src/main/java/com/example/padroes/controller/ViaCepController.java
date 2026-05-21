package com.example.padroes.controller;

import com.example.padroes.model.Endereco;
import com.example.padroes.service.ViaCepService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

/**
 * Controller que expõe a Facade ViaCEP
 */
@RestController
@RequestMapping("/api/cep")
@Tag(name = "CEP (Facade)", description = "Consulta de CEP usando Facade para ViaCEP")
public class ViaCepController {
    
    private final ViaCepService viaCepService;
    
    @Autowired
    public ViaCepController(ViaCepService viaCepService) {
        this.viaCepService = viaCepService;
    }
    
    @GetMapping("/{cep}")
    @Operation(summary = "Buscar endereço por CEP", 
               description = "Consulta endereço completo usando a ViaCEP (Facade)")
    public ResponseEntity<?> buscarEndereco(
            @Parameter(description = "CEP no formato 00000000 ou 00000-000") 
            @PathVariable String cep) {
        try {
            Endereco endereco = viaCepService.buscarEndereco(cep);
            return ResponseEntity.ok(endereco);
        } catch (Exception e) {
            return ResponseEntity.badRequest().body("Erro: " + e.getMessage());
        }
    }
}