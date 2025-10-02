# API REST de Produtos

Uma aplicação REST API desenvolvida em Quarkus para gerenciamento de produtos, implementando operações CRUD completas.

## 🚀 Tecnologias

- **Java 21**
- **Quarkus 3.15.1** - Framework Java nativo para Kubernetes
- **PostgreSQL** - Banco de dados relacional
- **Hibernate ORM com Panache** - Simplificação do JPA
- **RESTEasy Reactive** - REST endpoints reativos
- **Hibernate Validator** - Validação de dados
- **SmallRye OpenAPI** - Documentação Swagger automática
- **Docker Compose** - Orquestração de containers

## 🏗️ Arquitetura

```
src/main/java/com/example/
├── controller/       # Controllers REST (endpoints)
├── service/          # Regras de negócio
├── repository/       # Acesso a dados (Panache)
├── model/            # Entidades JPA
├── dto/              # DTOs de Request/Response
├── mapper/           # Conversão entre DTOs e entidades
└── exception/        # Tratamento global de exceções
```

## 🛠️ Configuração e Execução

### Pré-requisitos

- Java 21+
- Docker e Docker Compose
- Maven 3.9+

### 1. Clonar e navegar para o projeto

```bash
cd /home/matheus_ludovico/crud_produtos/crud-produtos
```

### 2. Iniciar o banco de dados

```bash
docker-compose up -d
```

Isso iniciará:
- **PostgreSQL** na porta 5432
- **pgAdmin** na porta 5050 (admin@produtos.com / admin123)

### 3. Executar a aplicação

```bash
export MAVEN_HOME=/home/matheus_ludovico/tools/maven
export PATH=$PATH:$MAVEN_HOME/bin
./mvnw quarkus:dev
```

A aplicação estará disponível em: `http://localhost:8080`

## 📋 Endpoints da API

### Produtos

| Método | Endpoint | Descrição |
|--------|----------|-----------|
| `GET` | `/produtos` | Listar todos os produtos |
| `GET` | `/produtos?nome={nome}` | Filtrar produtos por nome |
| `GET` | `/produtos/{id}` | Buscar produto por ID |
| `POST` | `/produtos` | Criar novo produto |
| `PUT` | `/produtos/{id}` | Atualizar produto existente |
| `DELETE` | `/produtos/{id}` | Excluir produto |

### Modelo de Produto

```json
{
  "id": 1,
  "nome": "Notebook Dell",
  "descricao": "Notebook Dell Inspiron 15 polegadas",
  "preco": 2499.99
}
```

### Validações

- **nome**: obrigatório, máximo 30 caracteres
- **descricao**: opcional, máximo 50 caracteres
- **preco**: obrigatório, deve ser maior que zero

## 📖 Documentação

### Swagger UI
Acesse a documentação interativa em: `http://localhost:8080/swagger-ui`

### OpenAPI Spec
JSON da especificação: `http://localhost:8080/q/openapi`

## ✅ Exemplos de Uso

### Criar um produto

```bash
curl -X POST http://localhost:8080/produtos \
  -H "Content-Type: application/json" \
  -d '{
    "nome": "Smartphone Samsung",
    "descricao": "Galaxy S24 256GB",
    "preco": 1299.99
  }'
```

### Listar produtos

```bash
curl http://localhost:8080/produtos
```

### Buscar por ID

```bash
curl http://localhost:8080/produtos/1
```

### Atualizar produto

```bash
curl -X PUT http://localhost:8080/produtos/1 \
  -H "Content-Type: application/json" \
  -d '{
    "nome": "Smartphone Samsung Galaxy",
    "descricao": "Galaxy S24 Ultra 512GB",
    "preco": 1599.99
  }'
```

### Excluir produto

```bash
curl -X DELETE http://localhost:8080/produtos/1
```

## 🚦 Status HTTP

- `200 OK` - Operação bem-sucedida
- `201 Created` - Produto criado com sucesso
- `204 No Content` - Produto excluído com sucesso
- `400 Bad Request` - Dados de entrada inválidos
- `404 Not Found` - Produto não encontrado
- `500 Internal Server Error` - Erro interno do servidor

## 🔧 Desenvolvimento

### Executar testes

```bash
./mvnw test
```

### Build da aplicação

```bash
./mvnw package
```

### Executar aplicação empacotada

```bash
java -jar target/quarkus-app/quarkus-run.jar
```

## 🐳 Docker

### Build da imagem

```bash
./mvnw package -Dquarkus.package.type=container
```

### Executar com Docker

```bash
docker run -p 8080:8080 crud-produtos:1.0.0-SNAPSHOT
```

## ⚙️ Configurações

As principais configurações estão em `src/main/resources/application.properties`:

- Banco de dados PostgreSQL
- Configurações do Hibernate
- Swagger/OpenAPI
- CORS habilitado para desenvolvimento
- Logs com nível DEBUG para pacote com.example

## 📊 Banco de Dados

### Acesso ao pgAdmin

1. Acesse: `http://localhost:5050`
2. Login: `admin@produtos.com`
3. Senha: `admin123`
4. Adicione servidor PostgreSQL:
   - Host: `postgres`
   - Port: `5432`
   - Database: `produtos_db`
   - Username: `produtos_user`
   - Password: `produtos_pass`

## 🎯 Funcionalidades Implementadas

- ✅ CRUD completo de produtos
- ✅ Validação de dados com Bean Validation
- ✅ Tratamento global de exceções
- ✅ Documentação automática com Swagger
- ✅ Filtros por nome de produto
- ✅ Status HTTP corretos
- ✅ Arquitetura em camadas
- ✅ Configuração Docker Compose
- ✅ Dados de teste pré-carregados

## 🏆 Critérios de Avaliação Atendidos

- ✅ Uso correto dos métodos HTTP (GET, POST, PUT, DELETE)
- ✅ Status HTTP apropriados (200, 201, 204, 400, 404)
- ✅ Paths consistentes (`/produtos`, `/produtos/{id}`)
- ✅ Validações de entrada (nome máx 30, descrição máx 50, preço > 0)
- ✅ Estrutura organizada com separação de responsabilidades

