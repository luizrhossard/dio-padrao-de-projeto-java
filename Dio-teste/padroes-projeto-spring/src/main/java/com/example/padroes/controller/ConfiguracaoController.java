package com.example.padroes.controller;

import com.example.padroes.service.ConfiguracaoService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

/**
 * Controller que expõe o Singleton ConfiguracaoLoja via API
 */
@RestController
@RequestMapping("/api/configuracao")
@Tag(name = "Configuração (Singleton)", description = "Operações relacionadas à configuração da loja")
public class ConfiguracaoController {
    
    private final ConfiguracaoService configuracaoService;
    
    @Autowired
    public ConfiguracaoController(ConfiguracaoService configuracaoService) {
        this.configuracaoService = configuracaoService;
    }
    
    @GetMapping
    @Operation(summary = "Obter configuração da loja", 
               description = "Retorna as configurações atual da loja (Singleton)")
    public ResponseEntity<Map<String, Object>> obterConfiguracao() {
        return ResponseEntity.ok(configuracaoService.obterConfiguracao());
    }
    
    @PostMapping("/calcular/{precoBase}")
    @Operation(summary = "Calcular preço com impostos", 
               description = "Calcula o preço final com taxa de serviço e imposto")
    public ResponseEntity<Map<String, Object>> calcularPrecoFinal(@PathVariable double precoBase) {
        double precoFinal = configuracaoService.calcularPrecoFinal(precoBase);
        return ResponseEntity.ok(Map.of("precoOriginal", precoBase, "precoFinal", precoFinal));
    }
}