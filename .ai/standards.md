# Padrões de Projeto e Código

## Padrões de Código

1.  **Idioma**:
    -   Código (nomes de variáveis, métodos, classes): **Inglês**.
    -   Comentários e Javadoc/Docstrings: **Português** (para facilitar o entendimento do time).
    -   Git Commits: **Inglês** (Imperativo, ex: "Add ticket creation endpoint").

2.  **Clean Code**:
    -   Nomes descritivos e significativos.
    -   Métodos pequenos e com responsabilidade única.
    -   Evite números mágicos e strings hardcoded (use constantes ou Enums).

3.  **Formatação**:
    -   Siga o guia de estilo padrão da linguagem escolhida (ex: Google Style Guide para Java/Python).
    -   Use indentação consistente (espaços vs tabs conforme convenção da linguagem).

## Organização de Pacotes

A estrutura de diretórios deve refletir as camadas da arquitetura:

```
src/
  main/
    java/ (ou linguagem escolhida)
      com/empresa/helpdesk/
        config/       # Configurações globais (Swagger, Beans)
        controller/   # REST Controllers
        domain/       # Entidades e Value Objects
          entity/
          dto/
          enums/
        repository/   # Interfaces de acesso a dados
        service/      # Lógica de negócio
        exception/    # Classes de exceção e handlers globais
        util/         # Utilitários gerais
```

## Convenções de Nomenclatura

1.  **Classes**: PascalCase (ex: `TicketController`, `TicketService`).
2.  **Interfaces**: PascalCase, nomes podem descrever o comportamento (ex: `TicketRepository`).
3.  **Métodos e Variáveis**: camelCase (ex: `createTicket`, `ticketId`).
4.  **Constantes**: UPPER_SNAKE_CASE (ex: `MAX_PRIORITY_LEVEL`).
5.  **Endpoints REST**:
    -   Nomes no plural para recursos (ex: `/tickets`, `/users`).
    -   Use hífens para separar palavras na URL (kebab-case), se necessário.

## Boas Práticas

1.  **Imutabilidade**: Sempre que possível, use objetos imutáveis (ex: Records no Java 14+, dataclasses congeladas).
2.  **Validação**: Valide os dados na entrada da API (Controller) antes de passar para o Service.
3.  **Logs**: Logue eventos importantes e erros, mas evite logar dados sensíveis.
4.  **Testes**: O código deve ser testável. Escreva testes unitários para a camada de Service.
