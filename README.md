# 📌 Gerenciador de Tarefas (API REST)

API REST desenvolvida em **Java 17 + Spring Boot 3** para gerenciar tarefas, com **CRUD completo**, validação, paginação, filtros por prioridade/status e perfis de execução (H2 para desenvolvimento e MySQL para produção).

---

## 🚀 Funcionalidades
- Criar, listar, atualizar e deletar tarefas
- Marcar tarefa como **concluída** ou **reabrir**
- Filtro por **prioridade** (`LOW`, `MEDIUM`, `HIGH`)
- Filtro por **status** (concluída ou não)
- **Paginação e ordenação** nativas do Spring Data
- **Validações automáticas** com Bean Validation
- **Tratamento de erros** centralizado (Exception Handler)
- Perfis separados:
  - **Dev** → H2 (em memória/arquivo, fácil pra testar)
  - **Prod** → MySQL (via Docker ou local)

---

## 🛠️ Tecnologias
- **Java 17**
- **Spring Boot 3**
  - Spring Web
  - Spring Data JPA
  - Bean Validation
- **Banco de Dados**
  - H2 (Dev)
  - MySQL (Prod)
- **Swagger (springdoc-openapi)** → documentação automática
- **Maven** → build/gestão de dependências

---

## ⚙️ Como rodar o projeto

### 🔹 Pré-requisitos
- Java 17+
- Maven instalado
- (opcional para produção) Docker com MySQL

### 🔹 Clonar o repositório
```bash
git clone https://github.com/SEU-USUARIO/gerenciador-tarefas.git
cd gerenciador-tarefas
```

### 🔹 Rodar em modo DEV (H2)
No arquivo `application.properties`, ou no IntelliJ em **Active profiles**, defina:
```
spring.profiles.active=dev
```

Depois rode:
```bash
mvn spring-boot:run
```

Acesse:
- API: [http://localhost:8080/tasks](http://localhost:8080/tasks)
- Console H2: [http://localhost:8080/h2-console](http://localhost:8080/h2-console)
  - JDBC URL: `jdbc:h2:file:./data/gerenciadordev`

### 🔹 Rodar em modo PROD (MySQL via Docker)
Subir o banco:
```bash
docker compose up -d
```

Ativar o profile:
```
spring.profiles.active=prod
```

Rodar a aplicação:
```bash
mvn spring-boot:run -Dspring-boot.run.profiles=prod
```

---

## 📖 Endpoints principais

### 🔹 Criar tarefa
`POST /tasks`
```json
{
  "title": "Estudar Spring Boot",
  "description": "Finalizar CRUD com validação",
  "priority": "HIGH",
  "completed": false
}
```

### 🔹 Listar tarefas (com paginação e ordenação)
`GET /tasks?page=0&size=10&sort=creationDate,desc`

### 🔹 Buscar tarefa por ID
`GET /tasks/{id}`

### 🔹 Atualizar tarefa
`PUT /tasks/{id}`

### 🔹 Deletar tarefa
`DELETE /tasks/{id}`

### 🔹 Filtrar tarefas
`GET /tasks/search?priority=HIGH&completed=false&page=0&size=10`

---

## 📊 Documentação Swagger
- UI: [http://localhost:8080/swagger-ui.html](http://localhost:8080/swagger-ui.html)
- JSON: [http://localhost:8080/v3/api-docs](http://localhost:8080/v3/api-docs)

---

## 🐳 Rodando com Docker (opcional)
Gerar o JAR:
```bash
mvn clean package -DskipTests
```

Buildar a imagem:
```bash
docker build -t gerenciador-tarefas:1.0 .
```

Rodar:
```bash
docker run -p 8080:8080 gerenciador-tarefas:1.0
```

---

## 📌 Próximos Passos
- Criar testes unitários e de integração
- Implementar autenticação com JWT
- Adicionar CI/CD (GitHub Actions)
- Criar frontend (React ou Angular) consumindo esta API

---

✍️ **Autor:** [Felipe Bello](https://github.com/SEU-USUARIO)  
📅 **Projeto de portfólio — 2025**
