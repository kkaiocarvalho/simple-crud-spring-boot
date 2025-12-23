# Products API - Exemplos de cURL

Base URL: `http://localhost:8080`

> Cabeçalhos comuns:
> - `Content-Type: application/json`
> - opcional: `Cookie: JSESSIONID=...` ou `-u username:password` se o Spring Security estiver ativo

## Visão geral dos endpoints

- GET /products
  - Lista produtos.
  - Query params opcionais:
    - `page` (número, 0-based), `size` (número), `sort` (ex.: `name,asc`)
    - filtros: `name` (string), `minPriceInCents`, `maxPriceInCents`
  - Resposta: 200 OK, JSON array de produtos.

- GET /products/{id}
  - Retorna um produto pelo id.
  - Resposta: 200 OK com objeto JSON ou 404 Not Found se não existir.

- POST /products
  - Cria um novo produto.
  - Espera `name` (string) e `priceInCents` (inteiro).
  - Resposta: 201 Created, Location -> `/products/{id}` e corpo com o produto criado.

- PUT /products/{id}
  - Atualiza um produto existente (substituição completa).
  - Resposta: 200 OK com o produto atualizado ou 404 Not Found.

- DELETE /products/{id}
  - Remove um produto.
  - Resposta: 204 No Content se removido, 404 se não existir.

## Observações sobre priceInCents
- `priceInCents` deve ser um inteiro representando centavos (ex.: R$10,00 → `1000`).
- Não envie floats (evite problemas de precisão). Converta valores monetários para centavos no cliente.

## Exemplos de cURL

Criar (POST)
```bash
curl --location 'http://localhost:8080/products' \
  --header 'Content-Type: application/json' \
  --data '{ "name": "Doce", "priceInCents": 1000 }'
# Resposta esperada: 201 Created
# Exemplo de corpo de resposta:
# { "id": 1, "name": "Doce", "priceInCents": 1000 }
```

Listar (GET)
```bash
curl --location 'http://localhost:8080/products' \
  --header 'Accept: application/json'
# Resposta: 200 OK
# Exemplo:
# [{ "id":1, "name":"Doce", "priceInCents":1000 }, { ... }]
```

Buscar por id (GET)
```bash
curl --location 'http://localhost:8080/products/1' \
  --header 'Accept: application/json'
# Resposta: 200 OK ou 404 Not Found
```

Atualizar (PUT)
```bash
curl --location -X PUT 'http://localhost:8080/products/1' \
  --header 'Content-Type: application/json' \
  --data '{ "name": "Doce Atualizado", "priceInCents": 1200 }'
# Resposta: 200 OK
```

Remover (DELETE)
```bash
curl --location -X DELETE 'http://localhost:8080/products/1'
# Resposta: 204 No Content
```

Autenticação / Sessão
- Se o app usa Spring Security:
  - Basic auth:
    ```bash
    curl -u username:password --location 'http://localhost:8080/products'
    ```
  - Cookie de sessão:
    ```bash
    curl --cookie "JSESSIONID=..." --location 'http://localhost:8080/products'
    ```

Exemplos de erros comuns
- 400 Bad Request (validação)
  - Ex.: falta `name` ou `priceInCents` inválido
  - Corpo exemplo:
    ```json
    { "timestamp": "...", "status": 400, "errors": ["priceInCents must be positive"] }
    ```
- 404 Not Found
  - Quando o id não existe:
    ```json
    { "timestamp": "...", "status": 404, "error": "Not Found", "message": "Product not found" }
    ```

Dicas rápidas
- Use `-v` no cURL para inspecionar headers (Location, Set-Cookie).
- Para testes, converta valores monetários para centavos no cliente para evitar floats.
- Paginação: combine `page`, `size` e `sort` conforme necessário.
