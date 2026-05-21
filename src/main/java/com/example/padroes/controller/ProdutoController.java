package com.example.padroes.controller;

import com.example.padroes.model.Produto;
import com.example.padroes.repository.ProdutoRepository;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/produtos")
@Tag(name = "Produtos", description = "Operações CRUD de produtos")
public class ProdutoController {
    
    private final ProdutoRepository produtoRepository;
    
    @Autowired
    public ProdutoController(ProdutoRepository produtoRepository) {
        this.produtoRepository = produtoRepository;
    }
    
    @GetMapping
    @Operation(summary = "Listar produtos", description = "Lista todos os produtos cadastrados")
    public ResponseEntity<List<Produto>> listarProdutos() {
        return ResponseEntity.ok(produtoRepository.findAll());
    }
    
    @GetMapping("/{id}")
    @Operation(summary = "Buscar produto por ID", description = "Busca um produto específico pelo ID")
    public ResponseEntity<?> buscarPorId(@Parameter(description = "ID do produto") @PathVariable Long id) {
        return produtoRepository.findById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }
    
    @PostMapping
    @Operation(summary = "Criar produto", description = "Cria um novo produto")
    public ResponseEntity<Produto> criarProduto(@RequestBody Produto produto) {
        return ResponseEntity.ok(produtoRepository.save(produto));
    }
    
    @PutMapping("/{id}")
    @Operation(summary = "Atualizar produto", description = "Atualiza um produto existente")
    public ResponseEntity<?> atualizarProduto(
            @Parameter(description = "ID do produto") @PathVariable Long id,
            @RequestBody Produto produtoAtualizado) {
        return produtoRepository.findById(id)
                .map(produto -> {
                    produto.setNome(produtoAtualizado.getNome());
                    produto.setDescricao(produtoAtualizado.getDescricao());
                    produto.setPreco(produtoAtualizado.getPreco());
                    produto.setEstoque(produtoAtualizado.getEstoque());
                    return ResponseEntity.ok(produtoRepository.save(produto));
                })
                .orElse(ResponseEntity.notFound().build());
    }
    
    @PatchMapping("/{id}/estoque")
    @Operation(summary = "Atualizar estoque", description = "Atualiza apenas o estoque de um produto")
    public ResponseEntity<?> atualizarEstoque(
            @Parameter(description = "ID do produto") @PathVariable Long id,
            @RequestParam int quantidade) {
        return produtoRepository.findById(id)
                .map(produto -> {
                    produto.setEstoque(produto.getEstoque() + quantidade);
                    return ResponseEntity.ok(produtoRepository.save(produto));
                })
                .orElse(ResponseEntity.notFound().build());
    }
    
    @DeleteMapping("/{id}")
    @Operation(summary = "Deletar produto", description = "Remove um produto pelo ID")
    public ResponseEntity<?> deletarProduto(@Parameter(description = "ID do produto") @PathVariable Long id) {
        if (produtoRepository.existsById(id)) {
            produtoRepository.deleteById(id);
            return ResponseEntity.ok("Produto deletado com sucesso");
        }
        return ResponseEntity.notFound().build();
    }
}