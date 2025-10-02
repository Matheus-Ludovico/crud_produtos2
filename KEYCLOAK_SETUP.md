# Configuração do Keycloak para Autenticação OIDC

Este documento descreve como configurar o Keycloak para usar com a aplicação de produtos.

## 1. Executar o Keycloak

Execute o Keycloak usando Docker:

```bash
docker run -p 8180:8080 -e KEYCLOAK_ADMIN=admin -e KEYCLOAK_ADMIN_PASSWORD=admin quay.io/keycloak/keycloak:latest start-dev
```

Acesse: http://localhost:8180/admin
- Usuário: admin
- Senha: admin

## 2. Criar Realm

1. No console admin, clique em "Create realm"
2. Nome: `produtos-realm`
3. Clique em "Create"

## 3. Criar Client

1. Vá para "Clients" → "Create client"
2. Configure:
   - Client type: `OpenID Connect`
   - Client ID: `produtos-client`
   - Name: `Produtos API Client`
3. Próxima página:
   - Client authentication: `ON`
   - Authorization: `OFF`
   - Service accounts roles: `ON`
4. Próxima página:
   - Valid redirect URIs: `*`
   - Valid post logout redirect URIs: `*`
   - Web origins: `*`

## 4. Obter Client Secret

1. Vá para "Clients" → "produtos-client"
2. Aba "Credentials"
3. Copie o "Client secret"
4. Atualize o `application.properties`:
   ```properties
   quarkus.oidc.credentials.secret=SEU_CLIENT_SECRET_AQUI
   ```

## 5. Criar Roles

1. Vá para "Realm roles" → "Create role"
2. Crie as roles:
   - `admin`: Para administradores (CRUD completo)
   - `user`: Para usuários comuns (apenas leitura)

## 6. Criar Usuários de Teste

### Usuário Admin:
1. "Users" → "Create new user"
2. Username: `admin`
3. Email: `admin@test.com`
4. First name: `Admin`
5. Last name: `User`
6. "Create"
7. Aba "Credentials" → "Set password" → `admin123` (temporary: OFF)
8. Aba "Role mapping" → "Assign role" → Selecione `admin`

### Usuário Common:
1. "Users" → "Create new user"
2. Username: `user`
3. Email: `user@test.com`
4. First name: `Common`
5. Last name: `User`
6. "Create"
7. Aba "Credentials" → "Set password" → `user123` (temporary: OFF)
8. Aba "Role mapping" → "Assign role" → Selecione `user`

## 7. Testar Autenticação

### Obter Token (Admin):
```bash
curl -X POST \
  http://localhost:8180/realms/produtos-realm/protocol/openid-connect/token \
  -H 'Content-Type: application/x-www-form-urlencoded' \
  -d 'grant_type=password&client_id=produtos-client&client_secret=SEU_CLIENT_SECRET&username=admin&password=admin123'
```

### Obter Token (User):
```bash
curl -X POST \
  http://localhost:8180/realms/produtos-realm/protocol/openid-connect/token \
  -H 'Content-Type: application/x-www-form-urlencoded' \
  -d 'grant_type=password&client_id=produtos-client&client_secret=SEU_CLIENT_SECRET&username=user&password=user123'
```

### Usar Token nas Requisições:
```bash
# GET (permitido para admin e user)
curl -H "Authorization: Bearer SEU_TOKEN" http://localhost:8080/produtos

# POST (apenas admin)
curl -X POST \
  -H "Authorization: Bearer SEU_TOKEN_ADMIN" \
  -H "Content-Type: application/json" \
  -d '{"nome": "Produto Teste", "preco": 100.0, "categoria": "Teste"}' \
  http://localhost:8080/produtos
```

## Regras de Acesso Implementadas

- **GET /produtos** e **GET /produtos/{id}** → Roles: `admin` e `user`
- **POST /produtos** → Role: `admin` apenas
- **PUT /produtos/{id}** → Role: `admin` apenas
- **DELETE /produtos/{id}** → Role: `admin` apenas

## Troubleshooting

1. **Erro de conexão**: Verifique se o Keycloak está rodando na porta 8180
2. **Erro 401**: Verifique se o token está válido e não expirado
3. **Erro 403**: Verifique se o usuário tem a role necessária para o endpoint
4. **Client secret**: Certifique-se de que o client secret no application.properties está correto