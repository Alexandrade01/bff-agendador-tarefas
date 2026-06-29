# 📖 Guia Completo do Swagger UI

## 📌 Índice

1. [Introdução](#introdução)
2. [Acessando o Swagger](#acessando-o-swagger)
3. [Interface do Swagger](#interface-do-swagger)
4. [Autenticação](#autenticação)
5. [Testando Endpoints](#testando-endpoints)
6. [Schemas e Modelos](#schemas-e-modelos)
7. [Dicas e Truques](#dicas-e-truques)
8. [Troubleshooting](#troubleshooting)

---

## Introdução

O **Swagger UI** é uma interface web interativa que permite visualizar e testar todos os endpoints da API do BFF Agendador de Tarefas sem a necessidade de ferramentas externas como Postman ou cURL.

### Por que usar o Swagger?

- ✅ **Documentação Automática**: Sempre atualizada com o código
- ✅ **Testes Interativos**: Teste endpoints diretamente do navegador
- ✅ **Validação de Dados**: Veja requisitos e formatos esperados
- ✅ **Exemplos Práticos**: Modelos de request/response prontos
- ✅ **Sem Instalação**: Funciona diretamente no navegador

---

## Acessando o Swagger

### URL de Acesso

Após iniciar a aplicação na porta 8083:

🔗 **Swagger UI:** http://localhost:8083/swagger-ui/index.html

🔗 **OpenAPI JSON:** http://localhost:8083/v3/api-docs

### Verificação de Disponibilidade

```bash
# Teste se a aplicação está rodando
curl http://localhost:8083/actuator/health

# Acesse a especificação OpenAPI
curl http://localhost:8083/v3/api-docs | json_pp
```

---

## Interface do Swagger

### Visão Geral da Interface

```
┌────────────────────────────────────────────────────────────┐
│  BFF Agendador de Tarefas - API Documentation              │
│  [Authorize] 🔓                                    [Search] │
├────────────────────────────────────────────────────────────┤
│                                                              │
│  📁 Usuário - Cadastro e login de usuários                 │
│    ▼ POST   /usuario                                        │
│    ▼ POST   /usuario/login                                  │
│    ▼ GET    /usuario/getByEmail                            │
│    ▼ ...                                                    │
│                                                              │
│  📁 Tarefas - Cadastra tarefas de usuários                 │
│    ▼ POST   /tarefas                                        │
│    ▼ GET    /tarefas                                        │
│    ▼ GET    /tarefas/eventos                               │
│    ▼ ...                                                    │
│                                                              │
├────────────────────────────────────────────────────────────┤
│  Schemas                                                     │
│    ▶ TarefasDTORequest                                      │
│    ▶ UsuarioDTORequest                                      │
│    ▶ ...                                                    │
└────────────────────────────────────────────────────────────┘
```

### Componentes Principais

| Componente | Descrição |
|------------|-----------|
| **Authorize** 🔓 | Botão para configurar autenticação global |
| **Tags** | Agrupamento de endpoints por funcionalidade |
| **Endpoints** | Lista de todas as operações disponíveis |
| **Schemas** | Estrutura dos objetos de request/response |

---

## Autenticação

### Fluxo de Autenticação

```mermaid
graph LR
    A[Abrir Swagger] --> B[POST /usuario/login]
    B --> C[Copiar Token JWT]
    C --> D[Clicar em Authorize]
    D --> E[Colar Token]
    E --> F[Testar Endpoints Protegidos]
```

### Passo 1: Obter Token JWT

1. **Localize o endpoint de login:**
   - Expanda a seção **"Usuário"**
   - Encontre **POST /usuario/login**
   - Clique para expandir

2. **Execute o login:**
   - Clique no botão **"Try it out"**
   - Preencha o corpo da requisição:
   ```json
   {
     "email": "seu-email@exemplo.com",
     "senha": "sua-senha"
   }
   ```
   - Clique em **"Execute"**

3. **Copie o token retornado:**
   ```
   Bearer eyJhbGciOiJIUzI1NiIsInR5cCI6IkpXVCJ9.eyJzdWIiOiIxMjM0NTY3ODkwIiwibmFtZSI6IkpvaG4gRG9lIiwiaWF0IjoxNTE2MjM5MDIyfQ.SflKxwRJSMeKKF2QT4fwpMeJf36POk6yJV_adQssw5c
   ```

### Passo 2: Configurar Autenticação Global

1. **Clique no botão "Authorize"** 🔓 no topo da página

2. **Cole o token completo:**
   ```
   Bearer eyJhbGciOiJIUzI1NiIsInR5cCI6IkpXVCJ9...
   ```
   ⚠️ **Importante:** Inclua "Bearer " antes do token se ele não vier automaticamente

3. **Clique em "Authorize"**

4. **Feche o modal**

Agora todos os endpoints protegidos incluirão automaticamente o token de autenticação!

### Verificar Autenticação

Após configurar, você verá um cadeado fechado 🔒 ao lado dos endpoints que exigem autenticação.

---

## Testando Endpoints

### Anatomia de um Endpoint no Swagger

```
▼ POST /tarefas          Criar nova tarefa
  ━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━
  │ Summary: Criar nova tarefa
  │ Description: Cadastra uma nova tarefa para o usuário...
  │
  │ [Try it out]
  │
  │ Parameters
  │   ├─ Authorization (header) - Token JWT
  │   └─ Request body (required)
  │
  │ Request Body (application/json)
  │   [Example Value] [Model]
  │   {
  │     "nomeTarefa": "string",
  │     "descricao": "string",
  │     ...
  │   }
  │
  │ Responses
  │   ├─ 200 - Tarefa criada com sucesso
  │   ├─ 400 - Dados inválidos
  │   └─ 500 - Erro interno
  └─────────────────────────────────────────────────
```

### Exemplo Prático: Criar uma Tarefa

#### 1. Preparar o Endpoint

- Expanda **POST /tarefas**
- Clique em **"Try it out"**

#### 2. Preencher Parâmetros

**Request Body:**
```json
{
  "nomeTarefa": "Reunião Sprint Planning",
  "descricao": "Planejar as histórias do Sprint 15",
  "dataTarefa": "2026-07-01T09:00:00",
  "emailUsuario": "seu-email@exemplo.com"
}
```

💡 **Dica:** Clique em "Example Value" para ver um exemplo preenchido, depois personalize.

#### 3. Executar a Requisição

- Clique no botão **"Execute"**
- Aguarde a resposta

#### 4. Analisar a Resposta

**Código de Status:** 200 OK

**Response Body:**
```json
{
  "id": "507f1f77bcf86cd799439011",
  "nomeTarefa": "Reunião Sprint Planning",
  "descricao": "Planejar as histórias do Sprint 15",
  "dataTarefa": "2026-07-01T09:00:00",
  "emailUsuario": "seu-email@exemplo.com",
  "statusNotificacao": "PENDENTE",
  "dataCriacao": "2026-06-28T10:30:00"
}
```

**Response Headers:**
```
content-type: application/json
date: Wed, 28 Jun 2026 10:30:00 GMT
```

**cURL Equivalente:**
```bash
curl -X 'POST' \
  'http://localhost:8083/tarefas' \
  -H 'accept: application/json' \
  -H 'Authorization: Bearer eyJhbGc...' \
  -H 'Content-Type: application/json' \
  -d '{
  "nomeTarefa": "Reunião Sprint Planning",
  "descricao": "Planejar as histórias do Sprint 15",
  "dataTarefa": "2026-07-01T09:00:00",
  "emailUsuario": "seu-email@exemplo.com"
}'
```

---

## Schemas e Modelos

### Acessar Schemas

Role até o final da página Swagger para ver a seção **"Schemas"**.

### TarefasDTORequest

```json
{
  "nomeTarefa": "string",         // Obrigatório
  "descricao": "string",          // Obrigatório
  "dataTarefa": "2026-06-28T10:30:00",  // ISO 8601
  "emailUsuario": "string"        // Formato email válido
}
```

### UsuarioDTORequest

```json
{
  "nome": "string",               // Obrigatório
  "email": "user@example.com",    // Formato email válido
  "senha": "string",              // Mínimo 6 caracteres
  "enderecos": [                  // Opcional
    {
      "rua": "string",
      "numero": "string",
      "cidade": "string",
      "estado": "string",
      "cep": "string"
    }
  ],
  "telefones": [                  // Opcional
    {
      "ddd": "string",
      "numero": "string"
    }
  ]
}
```

### Entendendo os Campos

| Símbolo | Significado |
|---------|-------------|
| * | Campo obrigatório |
| (format) | Validação específica (email, date-time, etc.) |
| [...] | Array/Lista de objetos |
| nullable | Campo pode ser null |

---

## Dicas e Truques

### 🎯 Produtividade

1. **Atalhos de Teclado:**
   - `Ctrl + F` / `Cmd + F`: Buscar endpoints
   - `Esc`: Fechar modais

2. **Copiar como cURL:**
   - Após executar um request, role até "cURL"
   - Copie o comando completo para usar no terminal

3. **Favoritar Endpoints:**
   - Use marcadores do navegador para endpoints frequentes
   - Exemplo: `http://localhost:8083/swagger-ui/index.html#/Tarefas`

### 🔍 Debugging

1. **Ver Request Real:**
   - Após executar, veja "Request URL" e "Request Headers"
   - Útil para debug de problemas de autenticação

2. **Testar Diferentes Cenários:**
   - Use "Try it out" múltiplas vezes com dados diferentes
   - Teste casos de erro (dados inválidos, IDs inexistentes)

3. **Inspecionar Responses:**
   - Verifique headers de resposta
   - Analise códigos de status diferentes

### 💡 Boas Práticas

1. **Sempre Autentique Primeiro:**
   - Faça login antes de testar endpoints protegidos
   - Renove o token se expirar

2. **Use Dados Realistas:**
   - Preencha com dados que fazem sentido
   - Facilita testes e depuração

3. **Documente Seus Testes:**
   - Anote IDs retornados para usar em outros endpoints
   - Mantenha um log de tokens e credenciais de teste

---

## Troubleshooting

### Problema: Token Expirado

**Sintoma:** Erro 401 Unauthorized após algum tempo

**Solução:**
1. Faça login novamente no endpoint `/usuario/login`
2. Obtenha novo token
3. Atualize a autenticação (botão Authorize)

### Problema: CORS Error

**Sintoma:** Erro de CORS no console do navegador

**Solução:**
- Verifique se está acessando via `http://localhost:8083`
- Não use `127.0.0.1` se a aplicação está configurada para `localhost`

### Problema: 404 Not Found no Swagger

**Sintoma:** Página do Swagger não carrega

**Checklist:**
```bash
# 1. Verificar se a aplicação está rodando
curl http://localhost:8083/actuator/health

# 2. Verificar porta correta
netstat -ano | findstr :8083

# 3. Acessar URL completa
http://localhost:8083/swagger-ui/index.html
```

### Problema: Endpoints não aparecem

**Sintoma:** Swagger carrega mas está vazio

**Solução:**
1. Verifique se os controllers têm anotações `@RestController`
2. Confirme que SpringDoc está no `build.gradle`
3. Reinicie a aplicação
4. Limpe cache do navegador

### Problema: Erro 400 Bad Request

**Sintoma:** Endpoint retorna 400 ao executar

**Checklist:**
- ✅ Todos os campos obrigatórios estão preenchidos?
- ✅ Formato de data está correto (ISO 8601)?
- ✅ Email está em formato válido?
- ✅ JSON está bem formatado (sem vírgulas extras)?

**Exemplo de JSON inválido:**
```json
{
  "nomeTarefa": "Teste",
  "descricao": "Descrição",
  "dataTarefa": "28/06/2026",  // ❌ Formato errado
}  // ❌ Vírgula extra
```

**Correção:**
```json
{
  "nomeTarefa": "Teste",
  "descricao": "Descrição",
  "dataTarefa": "2026-06-28T10:00:00"
}
```

### Problema: Erro 403 Forbidden

**Sintoma:** Recurso não encontrado ou sem permissão

**Possíveis Causas:**
1. **Token inválido:** Verifique se o token está correto
2. **ID inexistente:** Confira se o ID do recurso existe
3. **Sem permissão:** Usuário não é dono do recurso

### Verificar Logs da Aplicação

Para ver detalhes de erros:

```powershell
# No terminal onde a aplicação está rodando
# Os logs aparecerão em tempo real
```

---

## Recursos Adicionais

### Documentação Oficial

- [Swagger UI](https://swagger.io/tools/swagger-ui/)
- [OpenAPI Specification](https://swagger.io/specification/)
- [SpringDoc](https://springdoc.org/)

### Tutoriais em Vídeo

- [Swagger Basics (YouTube)](https://www.youtube.com/results?search_query=swagger+tutorial)
- [OpenAPI 3.0 Tutorial](https://www.youtube.com/results?search_query=openapi+3+tutorial)

### Ferramentas Complementares

- **Postman:** Importar coleção via OpenAPI JSON
- **Insomnia:** Alternativa ao Postman
- **ReDoc:** Visualização alternativa da documentação

### Exportar Documentação

```bash
# Baixar especificação OpenAPI
curl http://localhost:8083/v3/api-docs > openapi.json

# Importar no Postman
# File > Import > openapi.json
```

---

## Conclusão

O Swagger UI é uma ferramenta poderosa que facilita:
- ✅ Desenvolvimento e testes de API
- ✅ Documentação sempre atualizada
- ✅ Comunicação entre equipes
- ✅ Onboarding de novos desenvolvedores

**👉 Próximos Passos:**
1. Pratique com cada endpoint
2. Teste diferentes cenários (sucesso e erro)
3. Documente casos de uso específicos do seu projeto
4. Compartilhe com sua equipe

---

**📞 Precisa de ajuda?**

Consulte o [README.md](../README.md) principal ou entre em contato com a equipe de desenvolvimento.

