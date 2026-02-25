# Arquitetura do Sistema

## Visão Geral
O Sistema de Gestão de Chamados (Help Desk) é uma aplicação focada no gerenciamento de solicitações de suporte. A arquitetura segue o estilo **API REST**, priorizando a simplicidade e a clareza na separação de responsabilidades. O sistema deve ser desenhado como um **MVP (Minimum Viable Product)**, evitando complexidades desnecessárias nesta fase inicial.

## Camadas do Sistema (API REST)

A aplicação deve ser estruturada nas seguintes camadas lógicas:

1.  **Controller (Camada de Apresentação)**:
    -   Responsável por receber as requisições HTTP.
    -   Validação básica de entrada (ex: campos obrigatórios).
    -   Chama a camada de Serviço.
    -   Retorna as respostas HTTP adequadas (status codes, JSON).
    -   **NÃO** deve conter regras de negócio.

2.  **Service (Camada de Negócio)**:
    -   Contém toda a lógica de negócio e regras do sistema.
    -   Responsável por orquestrar as operações.
    -   Chama a camada de Repositório interfaceada.
    -   Lança exceções de negócio que serão tratadas globalmente ou pelo Controller.

3.  **Repository (Camada de Dados)**:
    -   Responsável pela persistência e recuperação de dados.
    -   Abstrai o acesso ao banco de dados (neste MVP, em memória).
    -   Deve seguir o padrão Repository.

4.  **Domain (Modelo de Domínio)**:
    -   Contém as entidades do sistema (ex: Chamado).
    -   Pode conter lógica de validação intrínseca à entidade.
    -   DTOs (Data Transfer Objects) para comunicação entre camadas.

## Decisões Arquiteturais

1.  **Simplicidade (KISS - Keep It Simple, Stupid)**:
    -   Evite over-engineering. Solucione o problema da forma mais direta possível.
    -   Use injeção de dependência para desacoplar as camadas.

2.  **Stateless API**:
    -   A API não deve manter estado de sessão do cliente no servidor.

3.  **Tratamento de Erros Centralizado**:
    -   Utilize um mecanismo global (ex: Middleware ou Exception Handler) para capturar exceções e retornar respostas de erro padronizadas (Problem Details RFC 7807 é recomendado).

4.  **Segregação de DTOs e Entidades**:
    -   Nunca exponha as Entidades de Domínio diretamente na API. Use DTOs para Request e Response.

## Foco no MVP
-   **Autenticação/Autorização**: Simplificada ou mockada neste momento. O foco é o fluxo de chamados.
-   **Persistência**: Em memória (H2, SQLite em memória ou Listas estáticas) para facilitar o setup e desenvolvimento inicial.
