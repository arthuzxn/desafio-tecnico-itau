# desafio-tecnico-itau

Aplicação Spring Boot que gerencia transações financeiras e fornece estatísticas sobre elas. A aplicação permite adicionar transações, consultar estatísticas e deletar todas as transações.

Projeto desenvolvido como solução para o [desafio técnico do Itaú (vaga 99 júnior)](https://github.com/rafaellins-itau/desafio-itau-vaga-99-junior).

## Tecnologias

- Java 17
- Spring Boot 4 (Web MVC + Validation)
- Lombok
- Springdoc OpenAPI (Swagger UI)
- Maven (com wrapper incluso)
- JUnit 5

Não há banco de dados nem cache: conforme o enunciado, todas as transações ficam **em memória**.

## Como executar

Pré-requisito: JDK 17 ou superior.

```bash
git clone https://github.com/arthuzxn/desafio-tecnico-itau.git
cd desafio-tecnico-itau

# Linux / macOS
./mvnw spring-boot:run

# Windows
mvnw.cmd spring-boot:run
```

A aplicação sobe em `http://localhost:8080`.

## Endpoints

### `POST /transacao`: registrar uma transação

```json
{
  "valor": 123.45,
  "dataHora": "2026-12-11T12:34:56.789-03:00"
}
```

| Status | Quando |
|---|---|
| `201 Created` | Transação válida e registrada |
| `422 Unprocessable Entity` | Transação recusada pelas regras (valor negativo, data no futuro, campos ausentes) |
| `400 Bad Request` | JSON inválido ou que não pode ser interpretado |

Regras de validação:
- `valor` e `dataHora` são obrigatórios
- `valor` deve ser maior ou igual a zero
- `dataHora` não pode estar no futuro e segue o padrão ISO 8601

### `DELETE /transacao`: apagar todas as transações

Retorna `200 OK` sem corpo.

### `GET /estatistica`: estatísticas das transações recentes

Calcula as estatísticas apenas das transações que aconteceram dentro da janela de tempo configurada (por padrão, os últimos 60 segundos).

```json
{
  "count": 10,
  "sum": 1234.56,
  "avg": 123.456,
  "min": 12.34,
  "max": 123.56
}
```

Se não houver transações na janela, todos os valores retornam `0`.

## Configuração

A janela de tempo das estatísticas é configurável no `src/main/resources/application.yml`:

```yaml
estatistica:
  segundos: 60
```

O valor é validado na inicialização (`@NotNull` e `@Positive`). Se estiver ausente ou inválido, a aplicação não sobe.

## Documentação da API

Com a aplicação rodando, a documentação interativa fica disponível em:

- Swagger UI: `http://localhost:8080/swagger-ui.html`
- OpenAPI (JSON): `http://localhost:8080/v3/api-docs`

## Arquitetura

O projeto segue uma arquitetura em camadas:

```
src/main/java/br/com/arthur/desafio_tecnico_itau
├── Controller   → recebe as requisições HTTP e traduz o resultado em status
├── Service      → regras de negócio (validação das transações, cálculo das estatísticas)
├── Registry     → armazenamento em memória das transações
├── dto          → objetos de entrada da API e o mapper DTO → modelo
├── model        → modelo de domínio (Transacao) e objeto de resposta das estatísticas
└── Config       → propriedades configuráveis da aplicação
```

Fluxo de uma transação: `TransacaoController` → `TransacaoService` (valida) → `TransacaoRegistry` (converte o DTO em `Transacao` pelo `TransacaoMapper` e armazena).

### Decisões técnicas

- **DTO separado do modelo:** a API recebe um `TransacaoRequest`, mas o armazenamento guarda `Transacao`. Mudanças no contrato da API não afetam o domínio.
- **Encapsulamento do armazenamento:** `listarTransacoes()` devolve uma cópia imutável (`List.copyOf`), então ninguém fora do `TransacaoRegistry` consegue alterar a lista sem passar pelos métodos dele.
- **`BigDecimal` na entrada:** o valor monetário é recebido como `BigDecimal` para evitar perda de precisão. No cálculo das estatísticas ele é convertido para `double` usando `DoubleSummaryStatistics`, já que o formato de resposta do desafio é numérico de ponto flutuante.
- **Caso sem transações:** tratado antes do cálculo, pois o `DoubleSummaryStatistics` vazio retorna `Infinity` em `min` e `max`.

## Testes

```bash
./mvnw test
```

## Autor

Arthur: [github.com/arthuzxn](https://github.com/arthuzxn)