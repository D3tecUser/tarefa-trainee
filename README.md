# Ticket API

Esta API foi criada para uma aula prática de code review e refatoração com Java + Spring Boot.

Ela representa um sistema simples de chamados internos da empresa júnior D3TEC, mas foi construída propositalmente com vários problemas de arquitetura, modelagem, validação, regras de negócio e respostas HTTP.

O objetivo da atividade é que os alunos identifiquem e corrijam esses problemas durante a aula, discutindo melhorias passo a passo.

Esta não é uma implementação de produção.

## Tecnologias

- Java 21
- Spring Boot 3.x
- Maven
- Spring Web
- Spring Data JPA
- PostgreSQL
- Bean Validation / Jakarta Validation

## Estrutura inicial

```text
src/main/java/com/d3tec/ticketapi
├── TicketApiApplication.java
├── controller
│   └── TicketController.java
├── repository
│   └── TicketRepository.java
└── model
    └── Ticket.java
```

## Como preparar o banco PostgreSQL

É necessário ter o PostgreSQL instalado e rodando localmente antes de subir a aplicação.

Antes de rodar a API, crie o banco:

```sql
CREATE DATABASE ticket_api;
```

Se o usuário e a senha do seu PostgreSQL local forem diferentes, altere as propriedades abaixo no arquivo [application.properties](/Users/miguelsilvanogomesjunior/Workspace/trainee/src/main/resources/application.properties):

- `spring.datasource.username`
- `spring.datasource.password`

## Como executar

Com o banco já criado, rode:

```bash
mvn spring-boot:run
```

A aplicação deve subir na porta `8080`.

## Proposta da atividade

- A API possui problemas propositalmente inseridos.
- O objetivo é que os alunos identifiquem e corrijam os problemas.
- O projeto foi mantido simples e didático para facilitar a discussão em sala.
- A versão atual deve funcionar o suficiente para testes no Postman ou no Insomnia.

## Endpoints disponíveis

- `POST /tickets`
- `GET /tickets`
- `GET /tickets/{id}`
- `PATCH /tickets/{id}/start`
- `PATCH /tickets/{id}/finish`
- `PATCH /tickets/{id}/cancel`
- `DELETE /tickets/{id}`

## Sugestão de refatoração para a aula

1. Criar enums `TicketStatus` e `TicketPriority`
2. Trocar `String` por `Enum` na entidade
3. Criar DTO `CreateTicketRequest`
4. Adicionar validação com `@NotBlank` e `@NotNull`
5. Criar `TicketService`
6. Mover regras de negócio para o Service
7. Impedir transições inválidas de status:
   Novo chamado sempre começa como `OPEN`
   Apenas `OPEN` pode ir para `IN_PROGRESS`
   Apenas `IN_PROGRESS` pode ir para `DONE`
   `DONE` não pode ser cancelado
   `CANCELED` não pode ser iniciado nem finalizado
8. Melhorar respostas HTTP com `ResponseEntity`:
   `POST` deve retornar `201 Created`
   `DELETE` deve retornar `204 No Content`
9. Criar exceções específicas
10. Criar `GlobalExceptionHandler` com `@RestControllerAdvice`

## Desafio final sugerido

Implementar:

`PATCH /tickets/{id}/reopen`

Regras:

- Apenas chamados `CANCELED` podem ser reabertos.
- Ao reabrir, o status volta para `OPEN`.
- Chamados `DONE` não podem ser reabertos.

## Materiais de apoio

- [PROBLEMAS_DA_API.md](/Users/miguelsilvanogomesjunior/Workspace/trainee/PROBLEMAS_DA_API.md)
- [REQUESTS_EXEMPLOS.md](/Users/miguelsilvanogomesjunior/Workspace/trainee/REQUESTS_EXEMPLOS.md)
