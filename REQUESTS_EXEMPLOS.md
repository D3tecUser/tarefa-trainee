# Requests de Exemplo

## Criar chamado normal

`POST /tickets`

```json
{
  "title": "Corrigir bug no site",
  "description": "Página inicial não carrega",
  "status": "OPEN",
  "priority": "HIGH"
}
```

## Criar chamado já finalizado, que a API ruim deve aceitar inicialmente

`POST /tickets`

```json
{
  "title": "Chamado criado errado",
  "description": "Esse chamado não deveria nascer finalizado",
  "status": "DONE",
  "priority": "HIGH"
}
```

## Criar chamado com título vazio, que a API ruim deve aceitar inicialmente

`POST /tickets`

```json
{
  "title": "",
  "description": "Chamado sem título",
  "status": "OPEN",
  "priority": "LOW"
}
```

## Criar chamado com status inválido

`POST /tickets`

```json
{
  "title": "Status inválido",
  "description": "Esse status não deveria ser aceito",
  "status": "aberto",
  "priority": "urgente"
}
```

## Finalizar chamado diretamente

`PATCH /tickets/1/finish`

## Cancelar chamado finalizado

`PATCH /tickets/1/cancel`

## Buscar chamado inexistente

`GET /tickets/999`
