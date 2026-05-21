package com.example.padroes.component;

import com.example.padroes.model.Cliente;
import com.example.padroes.model.Endereco;
import com.example.padroes.model.Produto;
import com.example.padroes.repository.ClienteRepository;
import com.example.padroes.repository.ProdutoRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
public class DataInitializer implements CommandLineRunner {
    
    private final ClienteRepository clienteRepository;
    private final ProdutoRepository produtoRepository;
    
    public DataInitializer(ClienteRepository clienteRepository, ProdutoRepository produtoRepository) {
        this.clienteRepository = clienteRepository;
        this.produtoRepository = produtoRepository;
    }
    
    @Override
    public void run(String... args) {
        if (clienteRepository.count() == 0) {
            inicializarClientes();
        }
        
        if (produtoRepository.count() == 0) {
            inicializarProdutos();
        }
    }
    
    private void inicializarClientes() {
        Cliente c1 = new Cliente();
        c1.setNome("João Silva");
        c1.setEmail("joao@email.com");
        c1.setCpf("12345678901");
        c1.setEndereco(criarEndereco("01310200", "Av. Paulista", "Sala 1001", "Bela Vista", "São Paulo", "SP", "100"));
        
        Cliente c2 = new Cliente();
        c2.setNome("Maria Santos");
        c2.setEmail("maria@email.com");
        c2.setCpf("98765432109");
        c2.setEndereco(criarEndereco("30130100", "Av. Afonso Pena", "Apto 302", "Savassi", "Belo Horizonte", "MG", "150"));
        
        Cliente c3 = new Cliente();
        c3.setNome("Pedro Oliveira");
        c3.setEmail("pedro@email.com");
        c3.setCpf("45678912301");
        c3.setEndereco(criarEndereco("22021010", "Av. Atlântica", "Cobertura", "Copacabana", "Rio de Janeiro", "RJ", "500"));
        
        clienteRepository.saveAll(List.of(c1, c2, c3));
    }
    
    private void inicializarProdutos() {
        List<Produto> produtos = List.of(
            new Produto("Notebook Gamer", "Notebook 16GB RAM, RTX 4060", 5499.90, 15),
            new Produto("Mouse Razer", "Mouse sem fio 20000 DPI", 459.90, 50),
            new Produto("Teclado Mecânico", "Teclado RGB switch blue", 699.90, 30),
            new Produto("Monitor 27pol 4K", "Monitor IPS 144Hz", 2499.90, 20),
            new Produto("Headset Pro", "Headset 7.1 surround", 399.90, 45),
            new Produto("Webcam 4K", "Webcam com auto-foco", 599.90, 25),
            new Produto("Mouse Pad XL", "Mouse pad 90x40cm RGB", 149.90, 60),
            new Produto("Hub USB-C", "Hub 7 portas USB 3.0", 189.90, 40),
            new Produto("SSD 1TB NVMe", "SSD PCIe 4.0 leitura 7000MB/s", 499.90, 35),
            new Produto("Memória RAM 32GB", "RAM DDR5 5600MHz", 899.90, 20)
        );
        
        produtoRepository.saveAll(produtos);
    }
    
    private Endereco criarEndereco(String cep, String logradouro, String complemento, 
                                    String bairro, String cidade, String uf, String numero) {
        Endereco end = new Endereco();
        end.setCep(cep);
        end.setLogradouro(logradouro);
        end.setComplemento(complemento);
        end.setBairro(bairro);
        end.setLocalidade(cidade);
        end.setUf(uf);
        end.setNumero(numero);
        return end;
    }
}