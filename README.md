# Baozi Store – API REST

Trabalho de Desenvolvimento Web Back-End (UNINTER).
Aluno: Vitor Caetano – RU 4468045.

API REST para controle de clientes, produtos e pedidos da Baozi Store.

## Tecnologias

- Java 17+
- Spring Boot 3.5 (Web, Data JPA)
- H2 (padrão, arquivo local) ou MySQL (perfil `mysql`)
- Maven
- Postman

## Estrutura (MVC)

```
src/main/java/br/com/baozistore
├── BaoziStoreApplication.java
├── model        Cliente, Produto, Pedido
├── repository   ClienteRepository, ProdutoRepository, PedidoRepository
└── controller   ClienteController, ProdutoController, PedidoController
```

## Como executar

Com H2 (sem instalar nada):

```
mvn spring-boot:run
```

Ou abra o projeto no IntelliJ / VS Code / Eclipse e execute `BaoziStoreApplication`.

API: `http://localhost:8080`
Console H2: `http://localhost:8080/h2-console`
(JDBC URL `jdbc:h2:file:./data/baozistore`, usuário `sa`, senha vazia)

Com MySQL (ajuste usuário/senha em `application-mysql.properties`):

```
mvn spring-boot:run -Dspring-boot.run.profiles=mysql
```

## Endpoints

| Método | Rota | Descrição |
|---|---|---|
| POST | /clientes | Cadastrar cliente |
| GET | /clientes | Listar clientes |
| GET | /clientes/{id} | Consultar cliente por ID |
| PUT | /clientes/{id} | Atualizar cliente |
| DELETE | /clientes/{id} | Excluir cliente |
| POST | /produtos | Cadastrar produto |
| GET | /produtos | Listar produtos |
| GET | /produtos/{id} | Consultar produto por ID |
| PUT | /produtos/{id} | Atualizar produto |
| DELETE | /produtos/{id} | Excluir produto |
| POST | /pedidos | Registrar pedido |
| GET | /pedidos | Listar pedidos |
| GET | /pedidos/{id} | Consultar pedido por ID |
| PUT | /pedidos/{id} | Atualizar pedido |
| DELETE | /pedidos/{id} | Excluir pedido |

## Exemplos de JSON

Cliente:

```json
{ "nome": "Vitor Caetano4468045", "clienteDesde": "2026-12-07" }
```

Produto:

```json
{ "nome": "Baozi de Carne de Porco", "preco": 8.50, "estoque": true }
```

Pedido:

```json
{ "cliente": { "id": 1 }, "produto": { "id": 1 }, "quantidade": 6 }
```

## Postman

Importe `postman/BaoziStore.postman_collection.json` e execute as pastas na ordem 1 → 4.
Os IDs criados são salvos automaticamente em variáveis da coleção.
