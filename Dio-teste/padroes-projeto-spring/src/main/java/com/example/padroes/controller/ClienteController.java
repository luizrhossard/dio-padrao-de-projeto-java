package com.example.padroes.controller;

import com.example.padroes.model.Cliente;
import com.example.padroes.repository.ClienteRepository;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/clientes")
@Tag(name = "Clientes", description = "Operações CRUD de clientes")
public class ClienteController {
    
    private final ClienteRepository clienteRepository;
    
    @Autowired
    public ClienteController(ClienteRepository clienteRepository) {
        this.clienteRepository = clienteRepository;
    }
    
    @GetMapping
    @Operation(summary = "Listar clientes", description = "Lista todos os clientes cadastrados")
    public ResponseEntity<?> listarClientes() {
        return ResponseEntity.ok(clienteRepository.findAll());
    }
    
    @GetMapping("/{id}")
    @Operation(summary = "Buscar cliente por ID", description = "Busca um cliente específico pelo ID")
    public ResponseEntity<?> buscarPorId(@Parameter(description = "ID do cliente") @PathVariable Long id) {
        return clienteRepository.findById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }
    
    @GetMapping("/cpf/{cpf}")
    @Operation(summary = "Buscar cliente por CPF", description = "Busca um cliente pelo CPF")
    public ResponseEntity<?> buscarPorCpf(@Parameter(description = "CPF do cliente") @PathVariable String cpf) {
        Cliente cliente = clienteRepository.findByCpf(cpf);
        if (cliente == null) {
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.ok(cliente);
    }
    
    @PostMapping
    @Operation(summary = "Criar cliente", description = "Cria um novo cliente")
    public ResponseEntity<Cliente> criarCliente(@RequestBody Cliente cliente) {
        return ResponseEntity.ok(clienteRepository.save(cliente));
    }
    
    @PutMapping("/{id}")
    @Operation(summary = "Atualizar cliente", description = "Atualiza um cliente existente")
    public ResponseEntity<?> atualizarCliente(
            @Parameter(description = "ID do cliente") @PathVariable Long id,
            @RequestBody Cliente clienteAtualizado) {
        return clienteRepository.findById(id)
                .map(cliente -> {
                    cliente.setNome(clienteAtualizado.getNome());
                    cliente.setEmail(clienteAtualizado.getEmail());
                    cliente.setCpf(clienteAtualizado.getCpf());
                    if (clienteAtualizado.getEndereco() != null) {
                        cliente.setEndereco(clienteAtualizado.getEndereco());
                    }
                    return ResponseEntity.ok(clienteRepository.save(cliente));
                })
                .orElse(ResponseEntity.notFound().build());
    }
    
    @DeleteMapping("/{id}")
    @Operation(summary = "Deletar cliente", description = "Remove um cliente pelo ID")
    public ResponseEntity<?> deletarCliente(@Parameter(description = "ID do cliente") @PathVariable Long id) {
        if (clienteRepository.existsById(id)) {
            clienteRepository.deleteById(id);
            return ResponseEntity.ok("Cliente deletado com sucesso");
        }
        return ResponseEntity.notFound().build();
    }
}