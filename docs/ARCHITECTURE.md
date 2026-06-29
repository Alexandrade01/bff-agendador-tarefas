# 🏗️ Arquitetura do BFF Agendador de Tarefas

## 📑 Índice

1. [Visão Geral](#visão-geral)
2. [Padrão BFF](#padrão-bff-backend-for-frontend)
3. [Arquitetura em Camadas](#arquitetura-em-camadas)
4. [Fluxo de Dados](#fluxo-de-dados)
5. [Comunicação entre Microserviços](#comunicação-entre-microserviços)
6. [Segurança](#segurança)
7. [Padrões de Projeto](#padrões-de-projeto)
8. [Escalabilidade](#escalabilidade)

---

## Visão Geral

O **BFF Agendador de Tarefas** é um microserviço que atua como camada intermediária entre o frontend e três microserviços backend especializados.

### Diagrama de Alto Nível

```
┌──────────────────────────────────────────────────────────────┐
│                        FRONTEND                               │
│                  (Web, Mobile, Desktop)                       │
└───────────────────────────┬──────────────────────────────────┘
                            │
                            │ HTTPS/REST
                            │
┌───────────────────────────▼──────────────────────────────────┐
│                 BFF AGENDADOR DE TAREFAS                      │
│                      (Porta 8083)                             │
│                                                                │
│  ┌──────────────┐  ┌──────────────┐  ┌──────────────┐       │
│  │ Controllers   │  │  Services    │  │   Clients    │       │
│  │   (REST)      │->│  (Business)  │->│  (Feign)     │       │
│  └──────────────┘  └──────────────┘  └──────────────┘       │
│         │                 │                    │              │
│         │                 │                    │              │
│  ┌──────▼─────────────────▼────────────────────▼────────┐   │
│  │         Security & Exception Handling                 │   │
│  └───────────────────────────────────────────────────────┘   │
└────────────────────────────┬─────────────────────────────────┘
                             │
          ┌──────────────────┼──────────────────┐
          │                  │                   │
          ▼                  ▼                   ▼
┌──────────────────┐ ┌──────────────┐ ┌─────────────────┐
│   Microserviço   │ │ Microserviço │ │  Microserviço   │
│     Usuário      │ │   Tarefas    │ │   Notificação   │
│   (Porta 8080)   │ │(Porta 8081)  │ │  (Porta 8082)   │
└──────────────────┘ └──────────────┘ └─────────────────┘
```

---

## Padrão BFF (Backend for Frontend)

### O que é BFF?

O padrão **Backend for Frontend** é uma arquitetura onde cada tipo de cliente (web, mobile, etc.) tem seu próprio backend otimizado.

### Benefícios do BFF

| Benefício | Descrição |
|-----------|-----------|
| **Agregação** | Combina múltiplas chamadas em uma única |
| **Transformação** | Adapta dados ao formato ideal do frontend |
| **Redução de Complexidade** | Cliente não precisa conhecer vários serviços |
| **Otimização** | Requisições paralelas e cache customizado |
| **Segurança** | Camada adicional de proteção |

### Exemplo Prático

**Sem BFF:**
```
Frontend
  ├─> GET /usuarios (3 requisições)
  ├─> GET /tarefas
  └─> GET /notificacoes
```

**Com BFF:**
```
Frontend
  └─> GET /bff/dashboard (1 requisição)
       └─> BFF orquestra as 3 chamadas internamente
```

---

## Arquitetura em Camadas

O BFF segue uma arquitetura em camadas bem definida:

### 1. Camada de Apresentação (Controller)

**Responsabilidade:** Expor APIs REST e validar requisições

```java
@RestController
@RequestMapping("/tarefas")
public class TarefasController {
    
    @PostMapping
    public ResponseEntity<TarefasDTOResponse> gravarTarefa(
        @RequestBody TarefasDTORequest dto,
        @RequestHeader("Authorization") String token) {
        
        return ResponseEntity.ok(tarefasService.gravarTarefa(token, dto));
    }
}
```

**Características:**
- Anotações Swagger para documentação
- Validação de entrada
- Mapeamento HTTP (GET, POST, PUT, DELETE)
- Tratamento de headers

### 2. Camada de Negócio (Service)

**Responsabilidade:** Orquestrar lógica de negócio e chamadas aos microserviços

```java
@Service
@RequiredArgsConstructor
public class TarefasService {
    
    private final TarefasClient tarefasClient;
    
    public TarefasDTOResponse gravarTarefa(String token, TarefasDTORequest dto) {
        // Validações de negócio
        // Transformações necessárias
        // Chamada ao microserviço
        return tarefasClient.gravarTarefa(dto, token);
    }
}
```

**Características:**
- Lógica de negócio centralizada
- Transformação de DTOs
- Orquestração de múltiplos serviços
- Tratamento de erros de negócio

### 3. Camada de Integração (Client)

**Responsabilidade:** Comunicação com microserviços externos via OpenFeign

```java
@FeignClient(name = "tarefas-client", url = "${agendador-tarefas.url}")
public interface TarefasClient {
    
    @PostMapping
    TarefasDTOResponse gravarTarefa(
        @RequestBody TarefasDTORequest request,
        @RequestHeader("Authorization") String token
    );
}
```

**Características:**
- Abstração de comunicação HTTP
- Configuração declarativa
- Fallbacks e circuit breakers (futuro)
- Retry automático

### 4. Camada de Infraestrutura

**Responsabilidade:** Configurações transversais

```
infrastructure/
├── security/           # JWT, autenticação
├── exception/          # Tratamento global de erros
└── config/            # Configurações gerais
```

### Diagrama de Camadas

```
┌─────────────────────────────────────────────────────────┐
│                    Controllers                           │
│  - REST Endpoints                                        │
│  - Validação de entrada                                  │
│  - Documentação Swagger                                  │
└───────────────────────────┬─────────────────────────────┘
                            │
                            ▼
┌─────────────────────────────────────────────────────────┐
│                     Services                             │
│  - Lógica de negócio                                     │
│  - Orquestração de chamadas                             │
│  - Transformação de dados                               │
└───────────────────────────┬─────────────────────────────┘
                            │
                            ▼
┌─────────────────────────────────────────────────────────┐
│                     Clients                              │
│  - OpenFeign                                             │
│  - Comunicação HTTP                                      │
│  - Integração com microserviços                         │
└───────────────────────────┬─────────────────────────────┘
                            │
                            ▼
┌─────────────────────────────────────────────────────────┐
│                  Microserviços                           │
│  - Usuário, Tarefas, Notificação                        │
└─────────────────────────────────────────────────────────┘
```

---

## Fluxo de Dados

### Cenário: Criar uma Nova Tarefa

```sequence
Frontend->BFF: POST /tarefas
Note right of Frontend: JSON com dados da tarefa

BFF->BFF: Validar JWT Token
BFF->BFF: Validar dados de entrada

BFF->Microserviço Tarefas: POST /tarefas
Note right of BFF: Encaminhar request + token

Microserviço Tarefas->Database: INSERT INTO tarefas
Database->Microserviço Tarefas: Tarefa criada

Microserviço Tarefas->BFF: 200 OK + TarefaDTO
BFF->Frontend: 200 OK + TarefaDTO
```

### Fluxo com Múltiplos Serviços

**Exemplo:** Dashboard do usuário

```
1. Frontend solicita dashboard
       ↓
2. BFF recebe requisição
       ↓
3. BFF chama em paralelo:
   ├─> GET /usuario (dados do usuário)
   ├─> GET /tarefas (tarefas do usuário)
   └─> GET /notificacoes (notificações pendentes)
       ↓
4. BFF aguarda todas as respostas
       ↓
5. BFF agrega os dados
       ↓
6. BFF retorna objeto consolidado ao frontend
```

**Código ilustrativo:**
```java
@GetMapping("/dashboard")
public DashboardDTO getDashboard(@RequestHeader("Authorization") String token) {
    // Chamadas paralelas com CompletableFuture
    CompletableFuture<UsuarioDTO> usuario = 
        CompletableFuture.supplyAsync(() -> usuarioClient.getUsuario(token));
    
    CompletableFuture<List<TarefaDTO>> tarefas = 
        CompletableFuture.supplyAsync(() -> tarefasClient.getTarefas(token));
    
    // Aguardar todas as respostas
    CompletableFuture.allOf(usuario, tarefas).join();
    
    // Agregar dados
    return DashboardDTO.builder()
        .usuario(usuario.join())
        .tarefas(tarefas.join())
        .build();
}
```

---

## Comunicação entre Microserviços

### OpenFeign

O BFF utiliza **OpenFeign** para comunicação declarativa com microserviços.

#### Configuração

```yaml
# application.yaml
usuario:
  url: http://localhost:8080/usuario

agendador-tarefas:
  url: http://localhost:8081/tarefas

notificacao:
  url: http://localhost:8082/email
```

#### Client Definition

```java
@FeignClient(
    name = "usuario-client",
    url = "${usuario.url}",
    configuration = FeignConfig.class
)
public interface UsuarioClient {
    
    @PostMapping("/login")
    String login(@RequestBody LoginRequestDTO request);
    
    @GetMapping("/getByEmail")
    UsuarioDTOResponse getByEmail(
        @RequestParam String email,
        @RequestHeader("Authorization") String token
    );
}
```

### Tratamento de Erros

#### FeignErrorDecoder

```java
@Component
public class CustomErrorDecoder implements ErrorDecoder {
    
    @Override
    public Exception decode(String methodKey, Response response) {
        switch (response.status()) {
            case 400:
                return new BusinessException("Dados inválidos");
            case 401:
                return new UnauthorizedException("Token inválido");
            case 404:
                return new ResourceNotFoundException("Recurso não encontrado");
            default:
                return new Exception("Erro desconhecido");
        }
    }
}
```

### Resilience (Futuro)

Planejado para implementação:

```java
@CircuitBreaker(name = "tarefas", fallbackMethod = "getTarefasFallback")
@Retry(name = "tarefas", fallbackMethod = "getTarefasFallback")
public List<TarefaDTO> getTarefas(String token) {
    return tarefasClient.getTarefas(token);
}

private List<TarefaDTO> getTarefasFallback(Exception e) {
    return Collections.emptyList();
}
```

---

## Segurança

### Autenticação JWT

```
┌─────────────────────────────────────────────────────────┐
│                   Fluxo de Autenticação                  │
└─────────────────────────────────────────────────────────┘

1. Login
   Frontend -> BFF: POST /usuario/login {email, senha}
   BFF -> Microserviço Usuário: Validar credenciais
   Microserviço Usuário -> BFF: JWT Token
   BFF -> Frontend: JWT Token

2. Requisições Subsequentes
   Frontend -> BFF: GET /tarefas
                    Header: Authorization: Bearer <token>
   BFF -> Validar Token
   BFF -> Microserviço: Encaminhar request + token
```

### SecurityConfig

```java
@Configuration
@EnableWebSecurity
public class SecurityConfig {
    
    public static final String SECURITY_SCHEME = "bearerAuth";
    
    @Bean
    public SecurityFilterChain filterChain(HttpSecurity http) throws Exception {
        http
            .csrf().disable()
            .authorizeHttpRequests(auth -> auth
                .requestMatchers("/usuario/login", "/swagger-ui/**").permitAll()
                .anyRequest().authenticated()
            )
            .addFilterBefore(jwtAuthFilter, UsernamePasswordAuthenticationFilter.class);
        
        return http.build();
    }
}
```

### Propagação de Token

O BFF propaga o token JWT para os microserviços:

```java
@Service
public class TarefasService {
    
    public TarefasDTOResponse gravarTarefa(String token, TarefasDTORequest dto) {
        // Token é repassado para o microserviço
        return tarefasClient.gravarTarefa(dto, token);
    }
}
```

---

## Padrões de Projeto

### 1. DTO (Data Transfer Object)

Separação entre objetos de entrada e saída:

```
dto/
├── in/
│   ├── TarefasDTORequest.java
│   ├── UsuarioDTORequest.java
│   └── LoginRequestDTO.java
└── out/
    ├── TarefasDTOResponse.java
    └── UsuarioDTOResponse.java
```

**Benefícios:**
- Controle sobre dados expostos
- Versionamento de API facilitado
- Validação centralizada

### 2. Dependency Injection

```java
@Service
@RequiredArgsConstructor  // Lombok gera construtor
public class TarefasService {
    
    private final TarefasClient tarefasClient;  // Injetado automaticamente
    private final EmailService emailService;
}
```

### 3. Exception Handling Global

```java
@RestControllerAdvice
public class GlobalExceptionHandler {
    
    @ExceptionHandler(ResourceNotFoundException.class)
    public ResponseEntity<ErrorDTO> handleNotFound(ResourceNotFoundException ex) {
        return ResponseEntity
            .status(HttpStatus.NOT_FOUND)
            .body(new ErrorDTO(ex.getMessage()));
    }
}
```

### 4. Service Layer Pattern

Lógica de negócio isolada dos controllers:

```
Controller -> Service -> Client -> External Service
   ↓            ↓           ↓
 REST API    Business     HTTP
 Mapping     Logic      Communication
```

### 5. Client-Side Discovery

BFF conhece endpoints dos microserviços via configuração:

```yaml
usuario:
  url: http://localhost:8080/usuario
```

**Futuro:** Service Registry (Eureka)

---

## Escalabilidade

### Escalabilidade Horizontal

O BFF é stateless e pode ser escalado horizontalmente:

```
┌─────────────────┐
│  Load Balancer  │
└────────┬────────┘
         │
    ┌────┴────┐
    │         │
┌───▼──┐  ┌──▼───┐
│ BFF  │  │ BFF  │
│ :8083│  │ :8084│
└──────┘  └──────┘
```

### Configuração para Kubernetes

```yaml
apiVersion: apps/v1
kind: Deployment
metadata:
  name: bff-agendador-tarefas
spec:
  replicas: 3  # 3 instâncias
  selector:
    matchLabels:
      app: bff
  template:
    metadata:
      labels:
        app: bff
    spec:
      containers:
      - name: bff
        image: bff-agendador-tarefas:latest
        ports:
        - containerPort: 8083
        env:
        - name: USUARIO_URL
          value: "http://usuario-service:8080"
```

### Cache (Futuro)

Implementação de cache para reduzir chamadas:

```java
@Cacheable(value = "usuarios", key = "#email")
public UsuarioDTOResponse getUsuario(String email, String token) {
    return usuarioClient.getByEmail(email, token);
}
```

### Monitoring

Métricas importantes para monitorar:

- **Latência:** Tempo de resposta dos endpoints
- **Taxa de Erro:** Percentual de requisições falhadas
- **Throughput:** Requisições por segundo
- **Circuit Breaker Status:** Estado dos circuit breakers

---

## Considerações de Design

### Quando usar BFF?

✅ **Use quando:**
- Múltiplos tipos de clientes (web, mobile)
- Necessidade de agregar dados de vários serviços
- Clientes precisam de formatos de dados diferentes
- Lógica de orquestração complexa

❌ **Evite quando:**
- Sistema muito simples (CRUD básico)
- Apenas um tipo de cliente
- Microserviços podem ser acessados diretamente
- Overhead de manutenção não justifica benefícios

### Trade-offs

| Aspecto | Vantagem | Desvantagem |
|---------|----------|-------------|
| **Desempenho** | Agregação reduz chamadas | Hop adicional |
| **Manutenção** | Lógica centralizada | Mais um serviço para manter |
| **Complexidade** | Frontend simplificado | Backend mais complexo |
| **Latência** | Paralelização de chamadas | Latência agregada |

---

## Evolução Futura

### Roadmap Arquitetural

1. **Circuit Breaker (Resilience4j)**
   - Proteção contra falhas em cascata
   - Fallbacks inteligentes

2. **Service Mesh (Istio)**
   - Gerenciamento de tráfego
   - Observabilidade

3. **Event-Driven Architecture**
   - Kafka para notificações assíncronas
   - CQRS para leitura/escrita

4. **API Gateway**
   - Migração de funcionalidades para Kong/API Gateway
   - BFF focado em agregação

5. **GraphQL**
   - Alternativa ao REST
   - Cliente define dados necessários

---

## Conclusão

A arquitetura do BFF Agendador de Tarefas foi projetada para:

- ✅ Separar responsabilidades claramente
- ✅ Facilitar manutenção e evolução
- ✅ Permitir escalabilidade horizontal
- ✅ Simplificar integração do frontend
- ✅ Centralizar lógica de orquestração

**Princípios seguidos:**
- **SOLID**: Single Responsibility, Dependency Inversion
- **Clean Code**: Código legível e manutenível
- **12-Factor App**: Configuração externa, stateless

---

**📚 Referências:**

- [Pattern: Backend for Frontend](https://samnewman.io/patterns/architectural/bff/)
- [Microservices Patterns](https://microservices.io/patterns/)
- [Spring Cloud Documentation](https://spring.io/projects/spring-cloud)

