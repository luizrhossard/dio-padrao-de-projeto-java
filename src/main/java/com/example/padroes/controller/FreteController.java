package com.example.padroes.controller;

import com.example.padroes.service.FreteService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

/**
 * Controller que expõe o padrão Strategy para cálculo de frete
 */
@RestController
@RequestMapping("/api/frete")
@Tag(name = "Frete (Strategy)", description = "Operações de cálculo de frete usando padrão Strategy")
public class FreteController {
    
    private final FreteService freteService;
    
    @Autowired
    public FreteController(FreteService freteService) {
        this.freteService = freteService;
    }
    
    @GetMapping("/calcular/{tipo}")
    @Operation(summary = "Calcular frete por tipo", 
               description = "Calcula o valor do frete usando a estratégia específica (SEDEX, PAC, RETIRADA)")
    public ResponseEntity<Map<String, Object>> calcularFrete(
            @Parameter(description = "Tipo de frete: SEDEX, PAC ou RETIRADA") 
            @PathVariable String tipo,
            @Parameter(description = "Peso em kg") 
            @RequestParam(defaultValue = "1.0") double peso) {
        
        return ResponseEntity.ok(freteService.calcularFrete(tipo, peso));
    }
    
    @GetMapping("/comparar")
    @Operation(summary = "Comparar opções de frete", 
               description = "Compara todas as estratégias de frete disponíveis")
    public ResponseEntity<Map<String, Object>> compararFretes(
            @Parameter(description = "Peso em kg") 
            @RequestParam(defaultValue = "1.0") double peso) {
        
        return ResponseEntity.ok(freteService.compararFretes(peso));
    }
}