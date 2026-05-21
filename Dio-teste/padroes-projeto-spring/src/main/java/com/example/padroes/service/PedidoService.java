package com.example.padroes.service;

import com.example.padroes.chain.CadeiaValidacaoPedido;
import com.example.padroes.factory.PedidoFactory;
import com.example.padroes.model.Pedido;
import com.example.padroes.model.Produto;
import com.example.padroes.repository.PedidoRepository;
import com.example.padroes.strategy.FreteStrategy;
import com.example.padroes.strategy.FreteStrategyFactory;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Map;
import java.util.Optional;

/**
 * Service que coordena os padrões Factory, Chain of Responsibility e Strategy
 */
@Service
public class PedidoService {
    
    private final PedidoRepository pedidoRepository;
    private final PedidoFactory pedidoFactory;
    private final CadeiaValidacaoPedido cadeiaValidacao;
    private final FreteStrategyFactory freteStrategyFactory;
    
    public PedidoService(PedidoRepository pedidoRepository,
                        PedidoFactory pedidoFactory,
                        CadeiaValidacaoPedido cadeiaValidacao,
                        FreteStrategyFactory freteStrategyFactory) {
        this.pedidoRepository = pedidoRepository;
        this.pedidoFactory = pedidoFactory;
        this.cadeiaValidacao = cadeiaValidacao;
        this.freteStrategyFactory = freteStrategyFactory;
    }
    
    public Pedido criarPedido(Pedido pedido, String tipoFrete, double peso) {
        // Aplica Factory Method
        FreteStrategy freteStrategy = freteStrategyFactory.obterEstrategia(tipoFrete);
        double valorFrete = freteStrategy.calcularFrete(peso);
        
        Pedido novoPedido = pedidoFactory.criarPedido(
            pedido.getCliente(), 
            pedido.getProdutos(), 
            valorFrete
        );
        
        // Valida usando Chain of Responsibility
        List<String> erros = cadeiaValidacao.validar(novoPedido);
        if (!erros.isEmpty()) {
            throw new IllegalStateException("Validação falhou: " + String.join(", ", erros));
        }
        
        return pedidoRepository.save(novoPedido);
    }
    
    public List<String> validarPedido(Long pedidoId) {
        Optional<Pedido> pedidoOpt = pedidoRepository.findById(pedidoId);
        if (pedidoOpt.isEmpty()) {
            throw new RuntimeException("Pedido não encontrado: " + pedidoId);
        }
        
        return cadeiaValidacao.validar(pedidoOpt.get());
    }
    
    public List<Pedido> listarPedidos() {
        return pedidoRepository.findAll();
    }
    
    public Optional<Pedido> buscarPorId(Long id) {
        return pedidoRepository.findById(id);
    }
}