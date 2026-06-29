# 📋 BFF Agendador de Tarefas

<div align="center">

![Java](https://img.shields.io/badge/Java-17-orange)
![Spring Boot](https://img.shields.io/badge/Spring%20Boot-3.5.12-brightgreen)
![Swagger](https://img.shields.io/badge/Swagger-OpenAPI%203.0-green)
![License](https://img.shields.io/badge/license-MIT-blue)

**Backend for Frontend (BFF) para gerenciamento e agendamento de tarefas com sistema de notificação automatizado**

[Características](#-características) •
[Arquitetura](#-arquitetura) •
[Tecnologias](#-tecnologias) •
[Instalação](#-instalação) •
[Swagger](#-como-usar-o-swagger) •
[API](#-endpoints-da-api) •
[Exemplos](#-exemplos-de-uso)

</div>

---

## 📖 Sobre o Projeto

O **BFF Agendador de Tarefas** é um microserviço intermediário que atua como camada de orquestração entre o frontend e os microserviços de backend. Ele oferece uma API REST completa para gerenciamento de usuários, tarefas agendadas e sistema de notificações por email.

### 🎯 Principais Funcionalidades

- ✅ **Gerenciamento de Usuários**: Cadastro, autenticação, atualização e exclusão
- ✅ **Gerenciamento de Tarefas**: CRUD completo de tarefas agendadas
- ✅ **Sistema de Notificações**: Envio automatizado de emails via CRON
- ✅ **Autenticação JWT**: Segurança nas requisições
- ✅ **Documentação Swagger**: Interface interativa para testar APIs
- ✅ **Integração com Microserviços**: Comunicação via OpenFeign

---

## 🏗️ Arquitetura

Este projeto segue o padrão **BFF (Backend for Frontend)** e está integrado com três microserviços:

```
┌─────────────────────────────────────────────────────────────────┐
│                         FRONTEND                                 │
└────────────────────────┬────────────────────────────────────────┘
                         │
                         ▼
┌─────────────────────────────────────────────────────────────────┐
│              BFF AGENDADOR DE TAREFAS (Porta 8083)              │
│                                                                   │
│  ┌──────────────┐  ┌──────────────┐  ┌──────────────┐          │
│  │  Controllers  │  │   Services   │  │    Clients   │          │
│  └──────────────┘  └──────────────┘  └──────────────┘          │
│         │                 │                    │                 │
└─────────┼─────────────────┼────────────────────┼─────────────────┘
          │                 │                    │
          ▼                 ▼                    ▼
┌─────────────────┐ ┌───────────────────┐ ┌──────────────────┐
│   Microserviço  │ │   Microserviço    │ │  Microserviço    │
│     Usuário     │ │     Tarefas       │ │   Notificação    │
│  (Porta 8080)   │ │   (Porta 8081)    │ │   (Porta 8082)   │
└─────────────────┘ └───────────────────┘ └──────────────────┘
```

### 📁 Estrutura do Projeto

```
src/main/java/com/alexandre/bffagendador_tarefas/
├── controller/              # Controladores REST
│   ├── TarefasController.java
│   ├── UsuarioController.java
│   └── GlobalExceptionHandler.java
├── business/                # Lógica de negócio
│   ├── TarefasService.java
│   ├── UsuarioService.java
│   ├── EmailService.java
│   ├── CronService.java
│   ├── dto/
│   │   ├── in/             # DTOs de entrada
│   │   └── out/            # DTOs de saída
│   └── enums/
│       └── StatusNotificacaoEnum.java
└── infrastructure/          # Infraestrutura
    ├── client/             # Clientes Feign
    │   ├── TarefasClient.java
    │   ├── UsuarioClient.java
    │   └── EmailClient.java
    ├── exception/          # Exceções customizadas
    └── security/           # Configuração de segurança
```

---

## 🚀 Tecnologias

| Tecnologia | Versão | Descrição |
|------------|--------|-----------|
| **Java** | 17 | Linguagem de programação |
| **Spring Boot** | 3.5.12 | Framework principal |
| **Spring Cloud OpenFeign** | 2025.0.1 | Comunicação entre microserviços |
| **SpringDoc OpenAPI** | 2.8.16 | Geração de documentação Swagger |
| **Lombok** | - | Redução de código boilerplate |
| **Gradle** | - | Gerenciamento de dependências |

---

## 📦 Instalação

### Pré-requisitos

- Java 17 ou superior
- Gradle
- Docker (opcional)
- Microserviços dependentes rodando nas portas 8080, 8081 e 8082

### 1️⃣ Clonar o Repositório

```bash
git clone https://github.com/seu-usuario/bff-agendador-tarefas.git
cd bff-agendador-tarefas
```

### 2️⃣ Configurar Variáveis de Ambiente

Edite o arquivo `src/main/resources/application.yaml` conforme necessário:

```yaml
spring:
  application:
    name: bff-agendador-tarefas

usuario:
  url: http://localhost:8080/usuario
  email: admin@admin.com
  senha: 123456

agendador-tarefas:
  url: http://localhost:8081/tarefas

notificacao:
  url: http://localhost:8082/email

server:
  port: 8083

cron:
  horario: 0 */2 * * * ?  # Executa a cada 2 horas
```

### 3️⃣ Compilar o Projeto

**Windows:**
```powershell
.\gradlew.bat clean build
```

**Linux/Mac:**
```bash
./gradlew clean build
```

### 4️⃣ Executar a Aplicação

**Windows:**
```powershell
.\gradlew.bat bootRun
```

**Linux/Mac:**
```bash
./gradlew bootRun
```

A aplicação estará disponível em: `http://localhost:8083`

### 🐳 Executar com Docker

```bash
docker-compose up --build
```

---

## 📚 Como Usar o Swagger

O Swagger UI está disponível automaticamente após iniciar a aplicação e fornece uma interface interativa para testar todos os endpoints da API.

### Acessar o Swagger UI

🔗 **URL:** http://localhost:8083/swagger-ui/index.html

### 🎓 Tutorial Passo a Passo

#### 1. Acessar a Interface

Abra seu navegador e acesse a URL do Swagger. Você verá uma interface organizada por tags:
- **Usuário**: Operações relacionadas a usuários
- **Tarefas**: Operações relacionadas a tarefas

#### 2. Autenticar-se (Obter Token JWT)

Antes de usar endpoints protegidos, você precisa obter um token de autenticação:

1. Localize o endpoint **POST /usuario/login**
2. Clique em **"Try it out"**
3. Insira as credenciais no corpo da requisição:
```json
{
  "email": "seu-email@exemplo.com",
  "senha": "sua-senha"
}
```
4. Clique em **"Execute"**
5. **Copie o token JWT** retornado na resposta

#### 3. Configurar Autenticação Global

1. Clique no botão **"Authorize"** 🔓 no topo da página
2. Cole o token JWT completo (com "Bearer " se necessário)
3. Clique em **"Authorize"**
4. Agora todos os requests incluirão automaticamente o token

#### 4. Testar um Endpoint

**Exemplo - Criar uma Tarefa:**

1. Localize **POST /tarefas**
2. Clique em **"Try it out"**
3. Preencha o JSON de exemplo:
```json
{
  "nomeTarefa": "Reunião com cliente",
  "descricao": "Apresentação do projeto Q2",
  "dataTarefa": "2026-06-28T14:00:00",
  "emailUsuario": "seu-email@exemplo.com"
}
```
4. Clique em **"Execute"**
5. Visualize a resposta e o código de status

#### 5. Explorar Schemas

No Swagger, role até o final da página para ver os **Schemas**. Aqui você encontra:
- Estrutura completa dos DTOs
- Campos obrigatórios e opcionais
- Tipos de dados esperados
- Exemplos de valores

### 💡 Dicas de Uso do Swagger

| Dica | Descrição |
|------|-----------|
| 🔍 **Filtrar** | Use o campo de busca para encontrar endpoints específicos |
| 📋 **Copiar curl** | Cada request pode ser copiado como comando curl |
| 🎨 **Modelos** | Clique em "Model" ao lado de "Example Value" para ver a estrutura |
| ⚠️ **Validações** | Preste atenção nas validações indicadas nos schemas |
| 🔄 **Resetar** | Use "Clear" para limpar formulários preenchidos |

---

## 🔌 Endpoints da API

### 👤 Usuário

| Método | Endpoint | Descrição | Autenticação |
|--------|----------|-----------|--------------|
| `POST` | `/usuario` | Criar novo usuário | ❌ Não |
| `POST` | `/usuario/login` | Realizar login e obter token JWT | ❌ Não |
| `POST` | `/usuario/endereco` | Cadastrar endereço do usuário | ✅ Sim |
| `POST` | `/usuario/telefone` | Cadastrar telefone do usuário | ✅ Sim |
| `GET` | `/usuario/getByEmail` | Buscar usuário por email | ✅ Sim |
| `GET` | `/usuario/findAll` | Listar todos os usuários | ✅ Sim |
| `PUT` | `/usuario` | Atualizar dados do usuário | ✅ Sim |
| `PUT` | `/usuario/endereco` | Atualizar endereço | ✅ Sim |
| `PUT` | `/usuario/telefone` | Atualizar telefone | ✅ Sim |
| `DELETE` | `/usuario/deleteByEmail/{email}` | Excluir usuário por email | ✅ Sim |
| `DELETE` | `/usuario/deleteByEndereco/{id}` | Excluir endereço | ✅ Sim |
| `DELETE` | `/usuario/deleteByTelefone/{id}` | Excluir telefone | ✅ Sim |

### 📋 Tarefas

| Método | Endpoint | Descrição | Autenticação |
|--------|----------|-----------|--------------|
| `POST` | `/tarefas` | Criar nova tarefa agendada | ✅ Sim |
| `GET` | `/tarefas` | Listar todas as tarefas do usuário | ✅ Sim |
| `GET` | `/tarefas/eventos` | Buscar tarefas por período | ✅ Sim |
| `PUT` | `/tarefas` | Atualizar tarefa completamente | ✅ Sim |
| `PATCH` | `/tarefas` | Atualizar status de notificação | ✅ Sim |
| `DELETE` | `/tarefas` | Excluir tarefa por ID | ✅ Sim |

---

## 📝 Exemplos de Uso

### 1️⃣ Criar um Novo Usuário

**Request:**
```http
POST /usuario HTTP/1.1
Host: localhost:8083
Content-Type: application/json

{
  "nome": "João Silva",
  "email": "joao.silva@email.com",
  "senha": "senhaSegura123"
}
```

**Response:**
```json
{
  "id": 1,
  "nome": "João Silva",
  "email": "joao.silva@email.com",
  "dataCadastro": "2026-06-28T10:30:00"
}
```

### 2️⃣ Realizar Login

**Request:**
```http
POST /usuario/login HTTP/1.1
Host: localhost:8083
Content-Type: application/json

{
  "email": "joao.silva@email.com",
  "senha": "senhaSegura123"
}
```

**Response:**
```
Bearer eyJhbGciOiJIUzI1NiIsInR5cCI6IkpXVCJ9.eyJzdWIiOiJqb2FvLnNpbHZhQGVtYWlsLmNvbSIsImlhdCI6MTY5ODc1NjAwMH0.xxxxx
```

### 3️⃣ Criar uma Tarefa

**Request:**
```http
POST /tarefas HTTP/1.1
Host: localhost:8083
Content-Type: application/json
Authorization: Bearer eyJhbGciOiJIUzI1NiIsInR5cCI6IkpXVCJ9...

{
  "nomeTarefa": "Reunião de Planning",
  "descricao": "Definir sprints do próximo trimestre",
  "dataTarefa": "2026-06-30T09:00:00",
  "emailUsuario": "joao.silva@email.com"
}
```

**Response:**
```json
{
  "id": "507f1f77bcf86cd799439011",
  "nomeTarefa": "Reunião de Planning",
  "descricao": "Definir sprints do próximo trimestre",
  "dataTarefa": "2026-06-30T09:00:00",
  "emailUsuario": "joao.silva@email.com",
  "statusNotificacao": "PENDENTE",
  "dataCriacao": "2026-06-28T10:35:00"
}
```

### 4️⃣ Buscar Tarefas por Período

**Request:**
```http
GET /tarefas/eventos?dataInicial=2026-06-28T00:00:00&dataFinal=2026-06-30T23:59:59 HTTP/1.1
Host: localhost:8083
Authorization: Bearer eyJhbGciOiJIUzI1NiIsInR5cCI6IkpXVCJ9...
```

**Response:**
```json
[
  {
    "id": "507f1f77bcf86cd799439011",
    "nomeTarefa": "Reunião de Planning",
    "descricao": "Definir sprints do próximo trimestre",
    "dataTarefa": "2026-06-30T09:00:00",
    "statusNotificacao": "PENDENTE"
  },
  {
    "id": "507f1f77bcf86cd799439012",
    "nomeTarefa": "Code Review",
    "descricao": "Revisar PRs pendentes",
    "dataTarefa": "2026-06-29T14:00:00",
    "statusNotificacao": "NOTIFICADO"
  }
]
```

### 5️⃣ Atualizar Status de Notificação

**Request:**
```http
PATCH /tarefas?id=507f1f77bcf86cd799439011&status=NOTIFICADO HTTP/1.1
Host: localhost:8083
Authorization: Bearer eyJhbGciOiJIUzI1NiIsInR5cCI6IkpXVCJ9...
```

**Response:**
```json
{
  "id": "507f1f77bcf86cd799439011",
  "nomeTarefa": "Reunião de Planning",
  "statusNotificacao": "NOTIFICADO",
  "dataNotificacao": "2026-06-28T10:40:00"
}
```

### 6️⃣ Excluir uma Tarefa

**Request:**
```http
DELETE /tarefas?id=507f1f77bcf86cd799439011 HTTP/1.1
Host: localhost:8083
Authorization: Bearer eyJhbGciOiJIUzI1NiIsInR5cCI6IkpXVCJ9...
```

**Response:**
```
200 OK
```

---

## ⚙️ Sistema de Notificações (CRON)

O BFF possui um sistema automatizado de notificações que executa periodicamente:

### 🕐 Configuração do CRON

```yaml
cron:
  horario: 0 */2 * * * ?  # Executa a cada 2 horas
```

**Formato CRON:**
```
┌───────────── segundo (0-59)
│ ┌───────────── minuto (0-59)
│ │ ┌───────────── hora (0-23)
│ │ │ ┌───────────── dia do mês (1-31)
│ │ │ │ ┌───────────── mês (1-12)
│ │ │ │ │ ┌───────────── dia da semana (0-6)
│ │ │ │ │ │
0 */2 * * * ?
```

### 📧 Funcionamento

1. A cada 2 horas, o CronService busca tarefas pendentes
2. Filtra tarefas com data/hora próximas
3. Envia notificação por email ao usuário
4. Atualiza o status da tarefa para "NOTIFICADO"

### 💡 Exemplos de Configuração CRON

| Expressão | Descrição |
|-----------|-----------|
| `0 0 * * * ?` | A cada hora |
| `0 0 */6 * * ?` | A cada 6 horas |
| `0 0 8 * * ?` | Todos os dias às 8h |
| `0 0 9 * * MON-FRI` | Dias úteis às 9h |
| `0 0 0 1 * ?` | Primeiro dia de cada mês |

---

## 🔒 Segurança

### Autenticação JWT

O sistema utiliza **JSON Web Tokens (JWT)** para autenticação e autorização:

1. Usuário faz login com email e senha
2. Sistema retorna um token JWT
3. Token deve ser incluído no header `Authorization` de todas as requisições protegidas
4. Formato: `Authorization: Bearer {seu-token-jwt}`

### Headers de Segurança

Todos os endpoints protegidos exigem o header de autorização:

```http
Authorization: Bearer eyJhbGciOiJIUzI1NiIsInR5cCI6IkpXVCJ9...
```

---

## 🐛 Tratamento de Erros

O BFF possui um sistema global de tratamento de exceções que retorna respostas padronizadas:

### Códigos de Status HTTP

| Código | Descrição | Situação |
|--------|-----------|----------|
| `200` | OK | Operação realizada com sucesso |
| `400` | Bad Request | Dados inválidos ou mal formatados |
| `401` | Unauthorized | Credenciais inválidas |
| `403` | Forbidden | Recurso não encontrado ou sem permissão |
| `409` | Conflict | Recurso já existe (ex: email duplicado) |
| `500` | Internal Server Error | Erro interno do servidor |

### Exemplo de Resposta de Erro

```json
{
  "timestamp": "2026-06-28T10:45:00",
  "status": 403,
  "error": "Forbidden",
  "message": "Tarefa não encontrada para o ID informado",
  "path": "/tarefas"
}
```

---

## 📊 Status de Notificação

As tarefas possuem diferentes status de notificação:

```java
public enum StatusNotificacaoEnum {
    PENDENTE,      // Aguardando envio
    NOTIFICADO,    // Email enviado
    ERRO,          // Falha no envio
    CANCELADO      // Notificação cancelada
}
```

---

## 🧪 Testes

### Executar Testes

```bash
./gradlew test
```

### Cobertura de Testes

```bash
./gradlew test jacocoTestReport
```

O relatório será gerado em: `build/reports/jacoco/test/html/index.html`

---

## 🚀 Deploy

### Docker

O projeto inclui um `Dockerfile` e `docker-compose.yml` para facilitar o deploy:

```bash
# Build da imagem
docker build -t bff-agendador-tarefas:latest .

# Executar container
docker run -p 8083:8083 bff-agendador-tarefas:latest
```

### Variáveis de Ambiente

Para ambiente de produção, configure as seguintes variáveis:

```env
USUARIO_URL=http://microservico-usuario:8080/usuario
TAREFAS_URL=http://microservico-tarefas:8081/tarefas
NOTIFICACAO_URL=http://microservico-notificacao:8082/email
SERVER_PORT=8083
CRON_HORARIO=0 */2 * * * ?
```

---

## 📞 Contato e Suporte

Para dúvidas, sugestões ou problemas:

- 📧 Email: alexandre@exemplo.com
- 🐛 Issues: [GitHub Issues](https://github.com/seu-usuario/bff-agendador-tarefas/issues)
- 📖 Wiki: [Documentação Completa](https://github.com/seu-usuario/bff-agendador-tarefas/wiki)

---

## 📄 Licença

Este projeto está sob a licença MIT. Consulte o arquivo `LICENSE` para mais detalhes.

---

## 🤝 Contribuindo

Contribuições são bem-vindas! Para contribuir:

1. Fork o projeto
2. Crie uma branch para sua feature (`git checkout -b feature/MinhaFeature`)
3. Commit suas mudanças (`git commit -m 'Adiciona MinhaFeature'`)
4. Push para a branch (`git push origin feature/MinhaFeature`)
5. Abra um Pull Request

---

## 📈 Roadmap

- [ ] Implementar cache com Redis
- [ ] Adicionar métricas com Prometheus
- [ ] Implementar circuit breaker com Resilience4j
- [ ] Adicionar testes de integração
- [ ] Implementar logging centralizado
- [ ] Dashboard de monitoramento

---

<div align="center">

**Desenvolvido com ❤️ por Alexandre**

⭐ Se este projeto foi útil, considere dar uma estrela!

</div>

