# Stack Tecnológico

## Backend

1.  **Linguagem**: **Java 17 (ou superior)** ou **Python 3.10+**.
    -   *Nota*: A escolha final da linguagem deve ser consistente em todo o projeto. Se houver preferência por uma, documente aqui. Caso contrário, escolha a que o time tiver mais proficiência.

2.  **Framework**:
    -   **Java**: Spring Boot 3.x.
    -   **Python**: FastAPI.
    -   *Preferência*: Spring Boot pela robustez e facilidade de integração.

3.  **Banco de Dados**:
    -   **Em Memória**: H2 Database (Java) ou SQLite em memória (:memory:) (Python).
    -   *Justificativa*: Simplificar o setup e execução do MVP.

4.  **Ferramenta de Build**:
    -   **Java**: Maven 3.8+ ou Gradle 7+.
    -   **Python**: Poetry ou pip (com requirements.txt).

## Documentação da API

1.  **Swagger / OpenAPI 3.0**:
    -   Obrigatório para documentar todos os endpoints REST.
    -   Deve ser gerado automaticamente pelo framework (ex: Springdoc OpenAPI, FastAPI docs).
    -   A UI do Swagger deve estar acessível em `/swagger-ui.html` ou `/docs`.

## Outras Ferramentas (Opcionais)

1.  **Testes**: JUnit 5 (Java) / Pytest (Python).
2.  **Lombok** (Java): Recomendado para reduzir boilerplate code.
3.  **Docker**: Opcional para este MVP, mas desejável ter um `Dockerfile` básico.
