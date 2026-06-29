# 🚀 Guia de Início Rápido - Quick Start

## ⚡ Começar em 5 Minutos

Este guia vai te ajudar a ter o BFF rodando e testado em menos de 5 minutos.

---

## 📋 Pré-requisitos

Antes de começar, certifique-se de ter:

```powershell
# Verificar Java
java -version  # Deve mostrar Java 17 ou superior

# Verificar Gradle (opcional, o projeto tem wrapper)
gradle --version
```

---

## 🎯 Passo 1: Iniciar a Aplicação (1 minuto)

### Opção A: Via Gradle (Recomendado)

```powershell
# Navegar até o projeto
cd C:\repositorios\bff-agendador-tarefas

# Executar a aplicação
.\gradlew.bat bootRun
```

### Opção B: Via JAR compilado

```powershell
# Compilar
.\gradlew.bat clean build

# Executar
java -jar build\libs\bff-agendador-tarefas-0.0.1-SNAPSHOT.jar
```

### Verificar se está rodando

```powershell
# Deve retornar 200 OK
curl http://localhost:8083/actuator/health
```

**Saída esperada:**
```json
{"status":"UP"}
```

---

## 🌐 Passo 2: Acessar o Swagger (30 segundos)

1. Abra seu navegador
2. Acesse: http://localhost:8083/swagger-ui/index.html
3. Você verá a interface do Swagger com todos os endpoints

---

## 🧪 Passo 3: Primeiro Test e (3 minutos)

### 3.1 Criar um Usuário

**No Swagger:**
1. Encontre `POST /usuario`
2. Clique em "Try it out"
3. Cole este JSON:

```json
{
  "nome": "João Silva",
  "email": "joao.teste@email.com",
  "senha": "senha123"
}
```

4. Clique em "Execute"
5. ✅ Você deve receber status **200** com os dados do usuário criado

**Via cURL:**
```powershell
curl -X POST "http://localhost:8083/usuario" `
  -H "Content-Type: application/json" `
  -d '{
    "nome": "João Silva",
    "email": "joao.teste@email.com",
    "senha": "senha123"
  }'
```

### 3.2 Fazer Login

**No Swagger:**
1. Encontre `POST /usuario/login`
2. Clique em "Try it out"
3. Cole este JSON:

```json
{
  "email": "joao.teste@email.com",
  "senha": "senha123"
}
```

4. Clique em "Execute"
5. **IMPORTANTE:** Copie o token JWT retornado

**Via cURL:**
```powershell
curl -X POST "http://localhost:8083/usuario/login" `
  -H "Content-Type: application/json" `
  -d '{
    "email": "joao.teste@email.com",
    "senha": "senha123"
  }'
```

**Resposta esperada:**
```
Bearer eyJhbGciOiJIUzI1NiIsInR5cCI6IkpXVCJ9...
```

### 3.3 Configurar Autenticação no Swagger

1. Clique no botão **"Authorize"** 🔓 (topo da página)
2. Cole o token completo (com "Bearer ")
3. Clique em "Authorize"
4. Feche o modal

Agora você está autenticado! 🎉

### 3.4 Criar uma Tarefa

**No Swagger:**
1. Encontre `POST /tarefas`
2. Clique em "Try it out"
3. Cole este JSON:

```json
{
  "nomeTarefa": "Minha primeira tarefa",
  "descricao": "Teste do BFF Agendador",
  "dataTarefa": "2026-07-01T14:00:00",
  "emailUsuario": "joao.teste@email.com"
}
```

4. Clique em "Execute"
5. ✅ Tarefa criada! Guarde o **ID** retornado

**Via cURL:**
```powershell
$token = "Bearer eyJhbGc..."  # Seu token aqui

curl -X POST "http://localhost:8083/tarefas" `
  -H "Content-Type: application/json" `
  -H "Authorization: $token" `
  -d '{
    "nomeTarefa": "Minha primeira tarefa",
    "descricao": "Teste do BFF Agendador",
    "dataTarefa": "2026-07-01T14:00:00",
    "emailUsuario": "joao.teste@email.com"
  }'
```

### 3.5 Listar Suas Tarefas

**No Swagger:**
1. Encontre `GET /tarefas`
2. Clique em "Try it out"
3. Clique em "Execute"
4. ✅ Você verá a lista com a tarefa criada

**Via cURL:**
```powershell
curl -X GET "http://localhost:8083/tarefas" `
  -H "Authorization: $token"
```

---

## 🎉 Parabéns!

Você completou o Quick Start! Agora você:

- ✅ Criou um usuário
- ✅ Fez login e obteve token JWT
- ✅ Configurou autenticação
- ✅ Criou uma tarefa agendada
- ✅ Listou suas tarefas

---

## 🔥 Próximos Passos

### Explorar Mais Funcionalidades

#### 1. Buscar Tarefas por Período

```json
GET /tarefas/eventos
  ?dataInicial=2026-07-01T00:00:00
  &dataFinal=2026-07-31T23:59:59
```

#### 2. Atualizar uma Tarefa

```json
PUT /tarefas?id={tarefaId}
{
  "nomeTarefa": "Tarefa Atualizada",
  "descricao": "Nova descrição",
  "dataTarefa": "2026-07-02T15:00:00",
  "emailUsuario": "joao.teste@email.com"
}
```

#### 3. Atualizar Status de Notificação

```
PATCH /tarefas?id={tarefaId}&status=NOTIFICADO
```

#### 4. Excluir uma Tarefa

```
DELETE /tarefas?id={tarefaId}
```

---

## 💡 Dicas Úteis

### Atalhos no Swagger

| Ação | Como Fazer |
|------|------------|
| **Buscar endpoint** | Ctrl + F e digite o nome |
| **Copiar cURL** | Após executar, role até "cURL" e copie |
| **Ver schema** | Clique em "Model" ao lado de "Example Value" |
| **Limpar formulário** | Clique em "Clear" |

### Debugging

```powershell
# Ver logs da aplicação em tempo real
# (no terminal onde executou gradlew bootRun)

# Ver requisições HTTP
# Use o Developer Tools do navegador (F12) > Network
```

### Renovar Token Expirado

Se receber erro 401:
1. Faça login novamente (`POST /usuario/login`)
2. Copie o novo token
3. Atualize no botão "Authorize"

---

## 🐛 Troubleshooting Rápido

### Aplicação não inicia

```powershell
# Verificar se a porta 8083 está em uso
netstat -ano | findstr :8083

# Matar processo se necessário
taskkill /PID {numero_do_pid} /F

# Tentar novamente
.\gradlew.bat bootRun
```

### Erro ao conectar com microserviços

**Sintoma:** Endpoints retornam erro 500

**Solução:** Verifique se os microserviços dependentes estão rodando:
- Usuário: http://localhost:8080
- Tarefas: http://localhost:8081
- Notificação: http://localhost:8082

```yaml
# Em application.yaml, você pode ajustar as URLs:
usuario:
  url: http://localhost:8080/usuario

agendador-tarefas:
  url: http://localhost:8081/tarefas

notificacao:
  url: http://localhost:8082/email
```

### Swagger não carrega

1. Confirme que a aplicação está rodando
2. Use a URL completa: http://localhost:8083/swagger-ui/index.html
3. Limpe o cache do navegador (Ctrl + Shift + Del)
4. Tente em modo anônimo

---

## 📚 Documentação Completa

Para mais detalhes, consulte:

- 📖 [README Principal](../README.md)
- 📚 [Guia Completo do Swagger](SWAGGER_GUIDE.md)
- 🏗️ [Documentação de Arquitetura](ARCHITECTURE.md)
- 📊 [Resumo Executivo](EXECUTIVE_SUMMARY.md)
- 💻 [Exemplos de API](API_EXAMPLES.md)

---

## 🎯 Checklist de Verificação

Antes de considerar o setup completo, confirme:

- [ ] Aplicação rodando na porta 8083
- [ ] Swagger acessível e carregando corretamente
- [ ] Conseguiu criar usuário
- [ ] Conseguiu fazer login e obter token
- [ ] Conseguiu criar tarefa autenticado
- [ ] Conseguiu listar tarefas

Se marcou todos, você está pronto! 🚀

---

## 🤝 Precisa de Ajuda?

- 📧 Email: suporte@exemplo.com
- 💬 Chat: #bff-agendador (Slack)
- 📝 Issues: [GitHub Issues](https://github.com/seu-usuario/bff-agendador-tarefas/issues)

---

<div align="center">

**🎊 Bem-vindo ao BFF Agendador de Tarefas!**

Agora você está pronto para explorar todas as funcionalidades do sistema.

</div>

