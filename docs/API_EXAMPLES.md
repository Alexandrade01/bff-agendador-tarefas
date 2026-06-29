# 💻 Exemplos Práticos de API

## 📑 Índice

1. [Gerenciamento de Usuários](#gerenciamento-de-usuários)
2. [Gerenciamento de Tarefas](#gerenciamento-de-tarefas)
3. [Cenários Completos](#cenários-completos)
4. [Tratamento de Erros](#tratamento-de-erros)
5. [Exemplos em Diferentes Linguagens](#exemplos-em-diferentes-linguagens)

---

## Gerenciamento de Usuários

### 1. Criar Novo Usuário

#### Request
```http
POST /usuario HTTP/1.1
Host: localhost:8083
Content-Type: application/json

{
  "nome": "Maria Santos",
  "email": "maria.santos@empresa.com.br",
  "senha": "SenhaSegura@2026"
}
```

#### Response (200 OK)
```json
{
  "id": 1,
  "nome": "Maria Santos",
  "email": "maria.santos@empresa.com.br",
  "dataCadastro": "2026-06-28T10:30:45",
  "enderecos": [],
  "telefones": []
}
```

#### cURL (PowerShell)
```powershell
curl -X POST "http://localhost:8083/usuario" `
  -H "Content-Type: application/json" `
  -d '{
    "nome": "Maria Santos",
    "email": "maria.santos@empresa.com.br",
    "senha": "SenhaSegura@2026"
  }'
```

#### JavaScript (Fetch API)
```javascript
const response = await fetch('http://localhost:8083/usuario', {
  method: 'POST',
  headers: {
    'Content-Type': 'application/json'
  },
  body: JSON.stringify({
    nome: 'Maria Santos',
    email: 'maria.santos@empresa.com.br',
    senha: 'SenhaSegura@2026'
  })
});

const usuario = await response.json();
console.log('Usuário criado:', usuario);
```

---

### 2. Login e Obtenção de Token JWT

#### Request
```http
POST /usuario/login HTTP/1.1
Host: localhost:8083
Content-Type: application/json

{
  "email": "maria.santos@empresa.com.br",
  "senha": "SenhaSegura@2026"
}
```

#### Response (200 OK)
```
Bearer eyJhbGciOiJIUzI1NiIsInR5cCI6IkpXVCJ9.eyJzdWIiOiJtYXJpYS5zYW50b3NAZW1wcmVzYS5jb20uYnIiLCJpYXQiOjE3MTk1NzE4NDUsImV4cCI6MTcxOTU3NTQ0NX0.xxxxx
```

#### cURL (PowerShell)
```powershell
$response = curl -X POST "http://localhost:8083/usuario/login" `
  -H "Content-Type: application/json" `
  -d '{
    "email": "maria.santos@empresa.com.br",
    "senha": "SenhaSegura@2026"
  }'

# Salvar token em variável
$token = $response
```

#### JavaScript
```javascript
const response = await fetch('http://localhost:8083/usuario/login', {
  method: 'POST',
  headers: {
    'Content-Type': 'application/json'
  },
  body: JSON.stringify({
    email: 'maria.santos@empresa.com.br',
    senha: 'SenhaSegura@2026'
  })
});

const token = await response.text();
localStorage.setItem('authToken', token);
```

---

### 3. Buscar Usuário por Email

#### Request
```http
GET /usuario/getByEmail?email=maria.santos@empresa.com.br HTTP/1.1
Host: localhost:8083
Authorization: Bearer eyJhbGciOiJIUzI1NiIsInR5cCI6IkpXVCJ9...
```

#### Response (200 OK)
```json
{
  "id": 1,
  "nome": "Maria Santos",
  "email": "maria.santos@empresa.com.br",
  "dataCadastro": "2026-06-28T10:30:45",
  "enderecos": [
    {
      "id": 1,
      "rua": "Rua das Flores",
      "numero": "123",
      "bairro": "Centro",
      "cidade": "São Paulo",
      "estado": "SP",
      "cep": "01234-567"
    }
  ],
  "telefones": [
    {
      "id": 1,
      "ddd": "11",
      "numero": "98765-4321"
    }
  ]
}
```

#### cURL (PowerShell)
```powershell
curl -X GET "http://localhost:8083/usuario/getByEmail?email=maria.santos@empresa.com.br" `
  -H "Authorization: $token"
```

---

### 4. Cadastrar Endereço

#### Request
```http
POST /usuario/endereco HTTP/1.1
Host: localhost:8083
Content-Type: application/json
Authorization: Bearer eyJhbGciOiJIUzI1NiIsInR5cCI6IkpXVCJ9...

{
  "rua": "Av. Paulista",
  "numero": "1000",
  "bairro": "Bela Vista",
  "cidade": "São Paulo",
  "estado": "SP",
  "cep": "01310-100",
  "complemento": "Apto 42"
}
```

#### Response (200 OK)
```json
{
  "id": 2,
  "rua": "Av. Paulista",
  "numero": "1000",
  "bairro": "Bela Vista",
  "cidade": "São Paulo",
  "estado": "SP",
  "cep": "01310-100",
  "complemento": "Apto 42"
}
```

---

### 5. Cadastrar Telefone

#### Request
```http
POST /usuario/telefone HTTP/1.1
Host: localhost:8083
Content-Type: application/json
Authorization: Bearer eyJhbGciOiJIUzI1NiIsInR5cCI6IkpXVCJ9...

{
  "ddd": "11",
  "numero": "99999-8888"
}
```

#### Response (200 OK)
```json
{
  "id": 2,
  "ddd": "11",
  "numero": "99999-8888"
}
```

---

### 6. Atualizar Dados do Usuário

#### Request
```http
PUT /usuario HTTP/1.1
Host: localhost:8083
Content-Type: application/json
Authorization: Bearer eyJhbGciOiJIUzI1NiIsInR5cCI6IkpXVCJ9...

{
  "nome": "Maria Santos Silva",
  "email": "maria.santos@empresa.com.br",
  "senha": "NovaSenha@2026"
}
```

#### Response (200 OK)
```json
{
  "id": 1,
  "nome": "Maria Santos Silva",
  "email": "maria.santos@empresa.com.br",
  "dataAtualizacao": "2026-06-28T11:00:00"
}
```

---

### 7. Listar Todos os Usuários

#### Request
```http
GET /usuario/findAll HTTP/1.1
Host: localhost:8083
Authorization: Bearer eyJhbGciOiJIUzI1NiIsInR5cCI6IkpXVCJ9...
```

#### Response (200 OK)
```json
[
  {
    "id": 1,
    "nome": "Maria Santos Silva",
    "email": "maria.santos@empresa.com.br",
    "dataCadastro": "2026-06-28T10:30:45"
  },
  {
    "id": 2,
    "nome": "João Silva",
    "email": "joao@email.com",
    "dataCadastro": "2026-06-28T09:15:20"
  }
]
```

---

### 8. Excluir Usuário

#### Request
```http
DELETE /usuario/deleteByEmail/maria.santos@empresa.com.br HTTP/1.1
Host: localhost:8083
Authorization: Bearer eyJhbGciOiJIUzI1NiIsInR5cCI6IkpXVCJ9...
```

#### Response (200 OK)
```
Usuario com email maria.santos@empresa.com.br deletado !
```

---

## Gerenciamento de Tarefas

### 1. Criar Nova Tarefa

#### Request
```http
POST /tarefas HTTP/1.1
Host: localhost:8083
Content-Type: application/json
Authorization: Bearer eyJhbGciOiJIUzI1NiIsInR5cCI6IkpXVCJ9...

{
  "nomeTarefa": "Reunião de Alinhamento Q3",
  "descricao": "Discutir metas e objetivos do terceiro trimestre com a equipe de vendas",
  "dataTarefa": "2026-07-05T09:00:00",
  "emailUsuario": "maria.santos@empresa.com.br"
}
```

#### Response (200 OK)
```json
{
  "id": "507f1f77bcf86cd799439011",
  "nomeTarefa": "Reunião de Alinhamento Q3",
  "descricao": "Discutir metas e objetivos do terceiro trimestre com a equipe de vendas",
  "dataTarefa": "2026-07-05T09:00:00",
  "emailUsuario": "maria.santos@empresa.com.br",
  "statusNotificacao": "PENDENTE",
  "dataCriacao": "2026-06-28T10:45:30"
}
```

#### JavaScript
```javascript
const response = await fetch('http://localhost:8083/tarefas', {
  method: 'POST',
  headers: {
    'Content-Type': 'application/json',
    'Authorization': localStorage.getItem('authToken')
  },
  body: JSON.stringify({
    nomeTarefa: 'Reunião de Alinhamento Q3',
    descricao: 'Discutir metas e objetivos do terceiro trimestre',
    dataTarefa: '2026-07-05T09:00:00',
    emailUsuario: 'maria.santos@empresa.com.br'
  })
});

const tarefa = await response.json();
console.log('Tarefa criada:', tarefa);
```

---

### 2. Listar Todas as Tarefas do Usuário

#### Request
```http
GET /tarefas HTTP/1.1
Host: localhost:8083
Authorization: Bearer eyJhbGciOiJIUzI1NiIsInR5cCI6IkpXVCJ9...
```

#### Response (200 OK)
```json
[
  {
    "id": "507f1f77bcf86cd799439011",
    "nomeTarefa": "Reunião de Alinhamento Q3",
    "descricao": "Discutir metas e objetivos do terceiro trimestre",
    "dataTarefa": "2026-07-05T09:00:00",
    "statusNotificacao": "PENDENTE"
  },
  {
    "id": "507f1f77bcf86cd799439012",
    "nomeTarefa": "Apresentação para Cliente",
    "descricao": "Demo do novo produto",
    "dataTarefa": "2026-07-10T14:30:00",
    "statusNotificacao": "PENDENTE"
  }
]
```

---

### 3. Buscar Tarefas por Período

#### Request
```http
GET /tarefas/eventos?dataInicial=2026-07-01T00:00:00&dataFinal=2026-07-31T23:59:59 HTTP/1.1
Host: localhost:8083
Authorization: Bearer eyJhbGciOiJIUzI1NiIsInR5cCI6IkpXVCJ9...
```

#### Response (200 OK)
```json
[
  {
    "id": "507f1f77bcf86cd799439011",
    "nomeTarefa": "Reunião de Alinhamento Q3",
    "descricao": "Discutir metas e objetivos do terceiro trimestre",
    "dataTarefa": "2026-07-05T09:00:00",
    "statusNotificacao": "PENDENTE"
  },
  {
    "id": "507f1f77bcf86cd799439012",
    "nomeTarefa": "Apresentação para Cliente",
    "descricao": "Demo do novo produto",
    "dataTarefa": "2026-07-10T14:30:00",
    "statusNotificacao": "NOTIFICADO"
  },
  {
    "id": "507f1f77bcf86cd799439013",
    "nomeTarefa": "Code Review Semanal",
    "descricao": "Revisar PRs da equipe",
    "dataTarefa": "2026-07-15T16:00:00",
    "statusNotificacao": "PENDENTE"
  }
]
```

#### cURL (PowerShell)
```powershell
curl -X GET "http://localhost:8083/tarefas/eventos?dataInicial=2026-07-01T00:00:00&dataFinal=2026-07-31T23:59:59" `
  -H "Authorization: $token"
```

---

### 4. Atualizar Tarefa Completa

#### Request
```http
PUT /tarefas?id=507f1f77bcf86cd799439011 HTTP/1.1
Host: localhost:8083
Content-Type: application/json
Authorization: Bearer eyJhbGciOiJIUzI1NiIsInR5cCI6IkpXVCJ9...

{
  "nomeTarefa": "Reunião de Alinhamento Q3 - REMARCADA",
  "descricao": "Discutir metas, objetivos e budget do Q3",
  "dataTarefa": "2026-07-06T10:00:00",
  "emailUsuario": "maria.santos@empresa.com.br"
}
```

#### Response (200 OK)
```json
{
  "id": "507f1f77bcf86cd799439011",
  "nomeTarefa": "Reunião de Alinhamento Q3 - REMARCADA",
  "descricao": "Discutir metas, objetivos e budget do Q3",
  "dataTarefa": "2026-07-06T10:00:00",
  "emailUsuario": "maria.santos@empresa.com.br",
  "statusNotificacao": "PENDENTE",
  "dataAtualizacao": "2026-06-28T11:15:00"
}
```

---

### 5. Atualizar Status de Notificação

#### Request
```http
PATCH /tarefas?id=507f1f77bcf86cd799439011&status=NOTIFICADO HTTP/1.1
Host: localhost:8083
Authorization: Bearer eyJhbGciOiJIUzI1NiIsInR5cCI6IkpXVCJ9...
```

#### Response (200 OK)
```json
{
  "id": "507f1f77bcf86cd799439011",
  "nomeTarefa": "Reunião de Alinhamento Q3",
  "statusNotificacao": "NOTIFICADO",
  "dataNotificacao": "2026-06-28T11:20:00"
}
```

#### Valores Possíveis para Status
```
- PENDENTE: Aguardando envio de notificação
- NOTIFICADO: Email já enviado
- ERRO: Falha no envio do email
- CANCELADO: Notificação cancelada
```

---

### 6. Excluir Tarefa

#### Request
```http
DELETE /tarefas?id=507f1f77bcf86cd799439011 HTTP/1.1
Host: localhost:8083
Authorization: Bearer eyJhbGciOiJIUzI1NiIsInR5cCI6IkpXVCJ9...
```

#### Response (200 OK)
```
(Empty body)
```

#### cURL (PowerShell)
```powershell
curl -X DELETE "http://localhost:8083/tarefas?id=507f1f77bcf86cd799439011" `
  -H "Authorization: $token"
```

---

## Cenários Completos

### Cenário 1: Onboarding Completo de Usuário

```javascript
// 1. Criar usuário
const usuario = await fetch('http://localhost:8083/usuario', {
  method: 'POST',
  headers: { 'Content-Type': 'application/json' },
  body: JSON.stringify({
    nome: 'Carlos Oliveira',
    email: 'carlos@empresa.com',
    senha: 'Senha@123'
  })
}).then(r => r.json());

// 2. Fazer login
const token = await fetch('http://localhost:8083/usuario/login', {
  method: 'POST',
  headers: { 'Content-Type': 'application/json' },
  body: JSON.stringify({
    email: 'carlos@empresa.com',
    senha: 'Senha@123'
  })
}).then(r => r.text());

// 3. Cadastrar endereço
const endereco = await fetch('http://localhost:8083/usuario/endereco', {
  method: 'POST',
  headers: {
    'Content-Type': 'application/json',
    'Authorization': token
  },
  body: JSON.stringify({
    rua: 'Rua ABC',
    numero: '100',
    cidade: 'São Paulo',
    estado: 'SP',
    cep: '01234-567'
  })
}).then(r => r.json());

// 4. Cadastrar telefone
const telefone = await fetch('http://localhost:8083/usuario/telefone', {
  method: 'POST',
  headers: {
    'Content-Type': 'application/json',
    'Authorization': token
  },
  body: JSON.stringify({
    ddd: '11',
    numero: '98888-7777'
  })
}).then(r => r.json());

console.log('Onboarding completo!');
```

---

### Cenário 2: Agendar Múltiplas Tarefas

```javascript
const token = localStorage.getItem('authToken');
const email = 'carlos@empresa.com';

const tarefas = [
  {
    nomeTarefa: 'Daily Standup',
    descricao: 'Reunião diária da equipe',
    dataTarefa: '2026-07-01T09:00:00'
  },
  {
    nomeTarefa: 'Review de Código',
    descricao: 'Revisar PRs abertos',
    dataTarefa: '2026-07-01T14:00:00'
  },
  {
    nomeTarefa: 'Treinamento Spring Boot',
    descricao: 'Módulo 3: Segurança',
    dataTarefa: '2026-07-02T10:00:00'
  }
];

// Criar todas as tarefas em paralelo
const promises = tarefas.map(tarefa => 
  fetch('http://localhost:8083/tarefas', {
    method: 'POST',
    headers: {
      'Content-Type': 'application/json',
      'Authorization': token
    },
    body: JSON.stringify({
      ...tarefa,
      emailUsuario: email
    })
  }).then(r => r.json())
);

const tarefasCriadas = await Promise.all(promises);
console.log(`${tarefasCriadas.length} tarefas criadas com sucesso!`);
```

---

### Cenário 3: Dashboard de Tarefas

```javascript
async function getDashboard(token) {
  // Buscar usuário
  const usuario = await fetch(
    `http://localhost:8083/usuario/getByEmail?email=${email}`,
    {
      headers: { 'Authorization': token }
    }
  ).then(r => r.json());

  // Buscar todas as tarefas
  const tarefas = await fetch('http://localhost:8083/tarefas', {
    headers: { 'Authorization': token }
  }).then(r => r.json());

  // Separar por status
  const pendentes = tarefas.filter(t => t.statusNotificacao === 'PENDENTE');
  const notificadas = tarefas.filter(t => t.statusNotificacao === 'NOTIFICADO');

  // Tarefas do dia
  const hoje = new Date().toISOString().split('T')[0];
  const tarefasHoje = tarefas.filter(t => 
    t.dataTarefa.startsWith(hoje)
  );

  return {
    usuario,
    totalTarefas: tarefas.length,
    tarefasPendentes: pendentes.length,
    tarefasNotificadas: notificadas.length,
    tarefasHoje: tarefasHoje.length,
    tarefas
  };
}

// Uso
const dashboard = await getDashboard(token);
console.log('Dashboard:', dashboard);
```

---

## Tratamento de Erros

### Erro 400: Bad Request

#### Request Inválido
```json
{
  "nomeTarefa": "",  // ❌ Campo vazio
  "dataTarefa": "28/06/2026"  // ❌ Formato incorreto
}
```

#### Response
```json
{
  "timestamp": "2026-06-28T11:30:00",
  "status": 400,
  "error": "Bad Request",
  "message": "Dados inválidos fornecidos",
  "path": "/tarefas"
}
```

---

### Erro 401: Unauthorized

#### Request sem Token
```http
GET /tarefas HTTP/1.1
Host: localhost:8083
```

#### Response
```json
{
  "timestamp": "2026-06-28T11:30:00",
  "status": 401,
  "error": "Unauthorized",
  "message": "Credenciais inválidas",
  "path": "/tarefas"
}
```

---

### Erro 403: Forbidden

#### Request com ID Inexistente
```http
DELETE /tarefas?id=id_inexistente HTTP/1.1
Host: localhost:8083
Authorization: Bearer eyJhbGc...
```

#### Response
```json
{
  "timestamp": "2026-06-28T11:30:00",
  "status": 403,
  "error": "Forbidden",
  "message": "Tarefa não encontrada para o ID informado",
  "path": "/tarefas"
}
```

---

### Erro 409: Conflict

#### Request com Email Duplicado
```json
{
  "nome": "João",
  "email": "email_ja_existente@email.com",
  "senha": "senha123"
}
```

#### Response
```json
{
  "timestamp": "2026-06-28T11:30:00",
  "status": 409,
  "error": "Conflict",
  "message": "Usuário já cadastrado",
  "path": "/usuario"
}
```

---

### Erro 500: Internal Server Error

#### Response
```json
{
  "timestamp": "2026-06-28T11:30:00",
  "status": 500,
  "error": "Internal Server Error",
  "message": "Erro interno do servidor",
  "path": "/tarefas"
}
```

---

## Exemplos em Diferentes Linguagens

### Python (requests)

```python
import requests

BASE_URL = "http://localhost:8083"

# Login
response = requests.post(
    f"{BASE_URL}/usuario/login",
    json={
        "email": "usuario@email.com",
        "senha": "senha123"
    }
)
token = response.text

# Criar tarefa
headers = {"Authorization": token}
response = requests.post(
    f"{BASE_URL}/tarefas",
    headers=headers,
    json={
        "nomeTarefa": "Minha Tarefa",
        "descricao": "Descrição da tarefa",
        "dataTarefa": "2026-07-01T14:00:00",
        "emailUsuario": "usuario@email.com"
    }
)
tarefa = response.json()
print(f"Tarefa criada: {tarefa['id']}")
```

---

### C# (.NET)

```csharp
using System.Net.Http;
using System.Text;
using System.Text.Json;

var client = new HttpClient { BaseAddress = new Uri("http://localhost:8083") };

// Login
var loginData = new { email = "usuario@email.com", senha = "senha123" };
var content = new StringContent(
    JsonSerializer.Serialize(loginData),
    Encoding.UTF8,
    "application/json"
);

var response = await client.PostAsync("/usuario/login", content);
var token = await response.Content.ReadAsStringAsync();

// Criar tarefa
client.DefaultRequestHeaders.Add("Authorization", token);
var tarefaData = new {
    nomeTarefa = "Minha Tarefa",
    descricao = "Descrição",
    dataTarefa = "2026-07-01T14:00:00",
    emailUsuario = "usuario@email.com"
};

var contentTarefa = new StringContent(
    JsonSerializer.Serialize(tarefaData),
    Encoding.UTF8,
    "application/json"
);

response = await client.PostAsync("/tarefas", contentTarefa);
var tarefa = await response.Content.ReadAsStringAsync();
Console.WriteLine($"Tarefa criada: {tarefa}");
```

---

### Java (Spring RestTemplate)

```java
import org.springframework.http.*;
import org.springframework.web.client.RestTemplate;

RestTemplate restTemplate = new RestTemplate();
String baseUrl = "http://localhost:8083";

// Login
LoginRequestDTO loginRequest = new LoginRequestDTO(
    "usuario@email.com",
    "senha123"
);

HttpHeaders headers = new HttpHeaders();
headers.setContentType(MediaType.APPLICATION_JSON);

HttpEntity<LoginRequestDTO> requestEntity = new HttpEntity<>(loginRequest, headers);

ResponseEntity<String> response = restTemplate.exchange(
    baseUrl + "/usuario/login",
    HttpMethod.POST,
    requestEntity,
    String.class
);

String token = response.getBody();

// Criar tarefa
headers.set("Authorization", token);

TarefasDTORequest tarefaRequest = new TarefasDTORequest(
    "Minha Tarefa",
    "Descrição",
    LocalDateTime.parse("2026-07-01T14:00:00"),
    "usuario@email.com"
);

HttpEntity<TarefasDTORequest> tarefaEntity = new HttpEntity<>(tarefaRequest, headers);

ResponseEntity<TarefasDTOResponse> tarefaResponse = restTemplate.exchange(
    baseUrl + "/tarefas",
    HttpMethod.POST,
    tarefaEntity,
    TarefasDTOResponse.class
);

System.out.println("Tarefa criada: " + tarefaResponse.getBody().getId());
```

---

## Dicas de Integração

### 1. Armazenar Token JWT

```javascript
// Após login
const token = await response.text();
localStorage.setItem('authToken', token);

// Usar em requisições
const headers = {
  'Authorization': localStorage.getItem('authToken')
};
```

### 2. Renovar Token Automaticamente

```javascript
async function fetchWithAuth(url, options = {}) {
  let token = localStorage.getItem('authToken');
  
  const response = await fetch(url, {
    ...options,
    headers: {
      ...options.headers,
      'Authorization': token
    }
  });
  
  // Se token expirou
  if (response.status === 401) {
    // Fazer login novamente
    token = await login(email, senha);
    localStorage.setItem('authToken', token);
    
    // Tentar novamente
    return fetch(url, {
      ...options,
      headers: {
        ...options.headers,
        'Authorization': token
      }
    });
  }
  
  return response;
}
```

### 3. Interceptor de Erros

```javascript
async function apiRequest(url, options) {
  try {
    const response = await fetch(url, options);
    
    if (!response.ok) {
      const error = await response.json();
      throw new Error(error.message);
    }
    
    return response.json();
  } catch (error) {
    console.error('Erro na requisição:', error.message);
    // Exibir mensagem ao usuário
    alert(error.message);
    throw error;
  }
}
```

---

## Conclusão

Esta documentação cobre os principais cenários de uso da API. Para mais detalhes:

- 📖 [README Principal](../README.md)
- 📚 [Guia do Swagger](SWAGGER_GUIDE.md)
- 🚀 [Quick Start](QUICK_START.md)
- 🏗️ [Arquitetura](ARCHITECTURE.md)

**💡 Dica:** Use o Swagger UI para testar todos esses exemplos interativamente!

