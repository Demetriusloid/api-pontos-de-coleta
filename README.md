# API de Pontos de Coleta Seletiva

API REST em Java 17, Spring Boot e MySQL para o CRUD de pontos de coleta de um bairro.

## Requisitos

- Java 17 ou superior
- MySQL Server em execução
- Maven (ou Maven Wrapper, se adicionado pelo IntelliJ)

## Banco de dados

A aplicação cria o banco `api_pontos_coleta` e a tabela `pontos_de_coleta` na primeira execução. Configure o usuário e a senha do MySQL por variáveis de ambiente `DB_USERNAME` e `DB_PASSWORD`. Os valores padrão são `root` e senha vazia. No Windows PowerShell, antes de iniciar:

```powershell
$env:DB_USERNAME = "root"
$env:DB_PASSWORD = "sua senha do MySQL"
```

## Executar

Abra o projeto no IntelliJ IDEA e execute `br.com.escola.ApisApplication`, ou use:

```bash
mvn spring-boot:run
```

A API fica em `http://localhost:8082`. Swagger UI: `http://localhost:8082/swagger-ui.html`.

## Campos e validações

- `nome`: obrigatório, texto não vazio
- `endereco`: obrigatório, texto não vazio
- `bairro`: obrigatório, texto não vazio
- `materialAceito`: obrigatório e deve ser `PAPEL`, `PLASTICO`, `VIDRO` ou `METAL`
- `id`: gerado automaticamente pelo banco

## Rotas

| Método | Rota | Resposta |
|---|---|---|
| POST | `/pontos-de-coleta` | 201 Created |
| GET | `/pontos-de-coleta` | 200 OK |
| GET | `/pontos-de-coleta/{id}` | 200 OK; 404 se inexistente |
| PUT | `/pontos-de-coleta/{id}` | 200 OK; 404 se inexistente |
| DELETE | `/pontos-de-coleta/{id}` | 204 No Content; 404 se inexistente |

Dados inválidos retornam 400 Bad Request. Exemplos de requisições para Bruno ficam na pasta `bruno`.
