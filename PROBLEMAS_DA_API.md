# Problemas da API

Esta versão inicial da Ticket API foi construída de forma propositalmente problemática para servir como base de uma aula prática de code review e refatoração.

Os principais problemas inseridos são:

1. Controller acessa Repository diretamente
2. Entity usada como entrada da API
3. Falta de DTOs
4. Falta de validação
5. Status e prioridade como String
6. Regras de transição de status incorretas
7. Uso perigoso de `Optional.get()`
8. Respostas HTTP inadequadas
9. Falta de tratamento global de erros
