package com.example.padroes.controller;

import com.example.padroes.model.Pedido;
import com.example.padroes.service.PedidoService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

/**
 * Controller que expõe operações de pedidos usando Factory + Chain + Strategy
 */
@RestController
@RequestMapping("/api/pedidos")
@Tag(name = "Pedidos (Factory + Chain)", description = "Operações de pedidos usando Factory Method e Chain of Responsibility")
public class PedidoController {
    
    private final PedidoService pedidoService;
    
    @Autowired
    public PedidoController(PedidoService pedidoService) {
        this.pedidoService = pedidoService;
    }
    
    @GetMapping
    @Operation(summary = "Listar pedidos", description = "Lista todos os pedidos cadastrados")
    public ResponseEntity<List<Pedido>> listarPedidos() {
        return ResponseEntity.ok(pedidoService.listarPedidos());
    }
    
    @GetMapping("/{id}")
    @Operation(summary = "Buscar pedido por ID", description = "Busca um pedido específico pelo ID")
    public ResponseEntity<Pedido> buscarPorId(
            @Parameter(description = "ID do pedido") @PathVariable Long id) {
        Optional<Pedido> pedido = pedidoService.buscarPorId(id);
        return pedido.map(ResponseEntity::ok)
                    .orElse(ResponseEntity.notFound().build());
    }
    
    @PostMapping
    @Operation(summary = "Criar pedido (Factory)", 
               description = "Cria um novo pedido usando Factory Method com validação Chain")
    public ResponseEntity<?> criarPedido(
            @RequestBody Pedido pedido,
            @Parameter(description = "Tipo de frete") 
            @RequestParam(defaultValue = "SEDEX") String tipoFrete,
            @Parameter(description = "Peso em kg") 
            @RequestParam(defaultValue = "1.0") double peso) {
        try {
            Pedido novoPedido = pedidoService.criarPedido(pedido, tipoFrete, peso);
            return ResponseEntity.ok(novoPedido);
        } catch (Exception e) {
            return ResponseEntity.badRequest().body("Erro: " + e.getMessage());
        }
    }
    
    @PostMapping("/{id}/validar")
    @Operation(summary = "Validar pedido (Chain)", 
               description = "Executa a cadeia de validação no pedido (Chain of Responsibility)")
    public ResponseEntity<?> validarPedido(
            @Parameter(description = "ID do pedido") @PathVariable Long id) {
        List<String> erros = pedidoService.validarPedido(id);
        if (erros.isEmpty()) {
            return ResponseEntity.ok("Pedido válido!");
        }
        return ResponseEntity.badRequest().body(erros);
    }
}