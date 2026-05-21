# Padroes de Projeto com Spring Boot

Projeto desenvolvido como evolucao do laboratorio [digitalinnovationone/lab-padroes-projeto-spring](https://github.com/digitalinnovationone/lab-padroes-projeto-spring), com adaptacoes proprias usando Spring Boot, H2, Swagger e Docker.

## Sobre o desafio

Este projeto se encaixa na proposta "Reproduzir e Evoluir" do desafio da DIO. A ideia foi usar o laboratorio oficial como referencia e, a partir dele, construir uma API com identidade propria, ampliando a quantidade de padroes aplicados e adicionando recursos de execucao com Docker.

## Justificativa curta

Parti do projeto de referencia da DIO sobre padroes de projeto com Spring e evolui a ideia para uma API de pedidos. Mantive a aplicacao pratica de padroes como Singleton, Strategy, Facade e Repository, e adicionei Factory Method, Chain of Responsibility, documentacao com Swagger e conteinerizacao com Docker. O resultado e um projeto inspirado no laboratorio original, mas expandido com regras de negocio e estrutura propria.

## Padroes aplicados

### Singleton

Centraliza a configuracao da loja em uma unica instancia.

- `ConfiguracaoLoja`
- `ConfiguracaoService`
- `ConfiguracaoController`

### Strategy

Permite variar o calculo do frete sem alterar a regra principal de criacao de pedidos.

- `FreteStrategy`
- `FretePac`
- `FreteSedex`
- `FreteRetirada`
- `FreteStrategyFactory`
- `FreteService`

### Facade

Simplifica o consumo da API ViaCEP por meio de uma interface unica para a aplicacao.

- `ViaCepFacade`
- `ViaCepService`
- `ViaCepController`

### Repository

Usa Spring Data JPA para persistencia e acesso aos dados.

- `ClienteRepository`
- `ProdutoRepository`
- `PedidoRepository`

### Factory Method

Centraliza a criacao de objetos `Pedido`, encapsulando regras de inicializacao.

- `PedidoFactory`

### Chain of Responsibility

Executa uma sequencia de validacoes antes da gravacao do pedido.

- `ValidadorPedido`
- `ValidadorCliente`
- `ValidadorEstoque`
- `ValidadorValorMinimo`
- `ValidadorLimiteItens`
- `CadeiaValidacaoPedido`

## Tecnologias utilizadas

- Java 17
- Spring Boot 3.2.0
- Spring Web
- Spring Data JPA
- H2 Database
- SpringDoc OpenAPI / Swagger
- Docker
- Docker Compose

## Estrutura da API

### Endpoints principais

- `GET /api/clientes`
- `POST /api/clientes`
- `GET /api/produtos`
- `POST /api/produtos`
- `GET /api/pedidos`
- `POST /api/pedidos?tipoFrete=SEDEX&peso=1.0`
- `POST /api/pedidos/{id}/validar`
- `GET /api/frete/calcular/{tipo}?peso=1.0`
- `GET /api/frete/comparar?peso=1.0`
- `GET /api/configuracao`
- `POST /api/configuracao/calcular/{precoBase}`
- `GET /api/cep/{cep}`

### Documentacao Swagger

Quando a aplicacao estiver em execucao:

- `http://localhost:8080/swagger-ui.html`
- `http://localhost:8080/api-docs`

## Como executar localmente

### Com Maven

```bash
mvn spring-boot:run
```

Se preferir, tambem e possivel gerar o artefato:

```bash
mvn clean package
java -jar target/padroes-projeto-spring-0.0.1-SNAPSHOT.jar
```

## Como executar com Docker

### Build da imagem

```bash
docker build -t padroes-projeto-spring .
```

### Executar container

```bash
docker run -p 8080:8080 padroes-projeto-spring
```

### Com Docker Compose

```bash
docker compose up --build
```

## Diferenciais em relacao ao laboratorio base

- expansao do exemplo original para um dominio de pedidos, clientes e produtos;
- inclusao dos padroes Factory Method e Chain of Responsibility;
- documentacao automatica com Swagger;
- suporte a execucao com Docker e Docker Compose;
- estrutura pronta para demonstracao em portfolio.

## Observacao

Este projeto foi inspirado no laboratorio oficial da DIO, mas nao busca ser uma copia literal. A proposta foi reaproveitar a base conceitual do repositorio de referencia e evoluir a implementacao com adaptacoes proprias.
