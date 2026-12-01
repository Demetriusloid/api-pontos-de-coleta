# API de Pontos de Coleta Seletiva

API RESTful em Java 17 com Spring Boot para cadastrar pontos de coleta seletiva de um bairro.

## Executar

Requisitos: JDK 17+ e Maven.

```bash
mvn spring-boot:run
```

A API inicia em `http://localhost:8080`.

## Campos

Todos os campos são obrigatórios:

- `nome`: nome do ponto de coleta.
- `endereco`: endereço do ponto.
- `bairro`: bairro onde fica o ponto.
- `materialAceito`: um material entre `PAPEL`, `PLASTICO`, `VIDRO` e `METAL`.

Cada ponto registra somente um tipo de material.

## Rotas

| Método | Rota | Ação |
| --- | --- | --- |
| `POST` | `/pontos-de-coleta` | Cadastra (`201`) |
| `GET` | `/pontos-de-coleta` | Lista; aceita `?materialAceito=VIDRO` e `?bairro=Centro` |
| `GET` | `/pontos-de-coleta/{id}` | Consulta pelo UUID |
| `PUT` | `/pontos-de-coleta/{id}` | Substitui os campos |
| `DELETE` | `/pontos-de-coleta/{id}` | Exclui (`204`) |

Exemplo de cadastro:

```json
{
  "nome": "Coleta Central",
  "endereco": "Rua das Flores, 123",
  "bairro": "Centro",
  "materialAceito": "PAPEL"
}
```

Os dados são mantidos em memória e reiniciados ao encerrar a aplicação. Identificadores inexistentes retornam `404`; dados inválidos retornam `400`.
