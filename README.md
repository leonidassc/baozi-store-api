# 🥟 Baozi Store API

API RESTful para a **Baozi Store**, uma loja fictícia de pãezinhos chineses recheados (baozi). Ela substitui as anotações manuais da loja e gerencia **clientes**, **produtos** e **pedidos**.

Atividade Prática da disciplina **Desenvolvimento Web Back End**, do curso de Engenharia de Software da UNINTER.

<p align="center">
  <img src="docs/images/produto-controller.png" height="320" alt="Código do ProdutoController no IntelliJ IDEA">
  <img src="docs/images/postman-produtos.png" height="320" alt="Resposta da API de produtos no Postman">
</p>

## Funcionalidades

CRUD completo para os três recursos:

- **Create:** `POST`
- **Read:** `GET` (lista e busca por ID)
- **Update:** `PUT` (completo) e `PATCH` (parcial)
- **Delete:** `DELETE`

## Tecnologias

- Java 25
- Spring Boot
- Spring Data JPA
- MySQL
- IntelliJ IDEA, DBeaver e Postman (desenvolvimento, banco de dados e testes)

## Estrutura

| Camada | Responsabilidade |
|---|---|
| `model` | Entidades |
| `repository` | Acesso ao banco de dados |
| `controller` | Endpoints REST (JSON) |

## Modelo de dados

| Entidade | Atributos |
|---|---|
| **Cliente** | `id` (Long), `nome` (String), `clienteDesde` (LocalDate) |
| **Produto** | `id` (Long), `nome` (String), `preco` (BigDecimal), `estoque` (Boolean) |
| **Pedido** | `id` (Long), `clienteId` (Long), `produtoId` (Long), `quantidade` (Integer) |

## Como executar

**Pré-requisitos:** JDK 25 e MySQL em execução.

1. Clone o repositório:

```bash
git clone https://github.com/leonidassc/baozi-store-api.git
cd baozi-store-api
```

2. Crie o banco de dados:

```sql
CREATE DATABASE baozistore_db;
```

3. Configure `src/main/resources/application.properties`:

```properties
spring.datasource.url=jdbc:mysql://localhost:3306/baozistore_db
spring.datasource.username=root
spring.datasource.password=${DB_PASSWORD}
spring.jpa.hibernate.ddl-auto=update
```

A senha do banco é lida da variável de ambiente `DB_PASSWORD`. Defina-a antes de iniciar a aplicação.

4. Inicie a aplicação:

```bash
./mvnw spring-boot:run
```

No Windows: `mvnw.cmd spring-boot:run`

URL base: `http://localhost:8080`

## Endpoints

Substitua `{recurso}` por `clientes`, `produtos` ou `pedidos`.

| Método | Rota | Ação | Respostas |
|---|---|---|---|
| `POST` | `/{recurso}` | Cadastrar | 201 |
| `GET` | `/{recurso}` | Listar todos | 200 |
| `GET` | `/{recurso}/{id}` | Buscar por ID | 200 / 404 |
| `PUT` | `/{recurso}/{id}` | Atualizar tudo | 200 / 404 |
| `PATCH` | `/{recurso}/{id}` | Atualizar parte | 200 / 404 |
| `DELETE` | `/{recurso}/{id}` | Excluir | 204 / 404 |

## Dados de teste

Os IDs abaixo consideram um banco vazio. Cadastre clientes e produtos antes dos pedidos.

### 1. Clientes — `POST /clientes`

```json
{ "nome": "Cliente 1", "clienteDesde": "2026-11-28" }
```

```json
{ "nome": "Cliente 2", "clienteDesde": "2026-05-21" }
```

### 2. Produtos — `POST /produtos`

```json
{ "nome": "Baozi de Carne Suína", "preco": 14.50, "estoque": true }
```

```json
{ "nome": "Baozi de Frango", "preco": 14.50, "estoque": true }
```

### 3. Pedidos — `POST /pedidos`

```json
{ "clienteId": 1, "produtoId": 1, "quantidade": 2 }
```

```json
{ "clienteId": 2, "produtoId": 2, "quantidade": 4 }
```

### 4. Atualização completa — `PUT /produtos/1`

```json
{
  "nome": "Baozi de Carne Suína",
  "preco": 15.00,
  "estoque": true
}
```

### 5. Atualização parcial — `PATCH /produtos/1`

```json
{
  "estoque": false
}
```

Para conferir o resultado, faça `GET /produtos/1`: o `preco` deve vir como `15.00` e o `estoque` como `false`.

## Autor

**Leônidas de Souza Costa**