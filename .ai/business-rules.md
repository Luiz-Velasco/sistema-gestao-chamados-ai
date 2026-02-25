# Regras de Negócio - Sistema de Chamados

## Entidades Principais

### Chamado (Ticket)
Representa uma solicitação de suporte.

-   **ID**: Identificador único (UUID ou Long auto-incremento).
-   **Título**: Resumo do problema (Obrigatório).
-   **Descrição**: Detalhes do problema (Obrigatório).
-   **Status**: Estado atual do chamado.
-   **Prioridade**: Nível de urgência.
-   **Data de Criação**: Timestamp de quando foi aberto.
-   **Data de Atualização**: Timestamp da última modificação.

## Enums e Domínios

### Status do Chamado
Os chamados devem transitar *apenas* pelos seguintes estados:

1.  **ABERTO (OPEN)**: Estado inicial ao criar o chamado.
2.  **EM_ANDAMENTO (IN_PROGRESS)**: Um técnico assumiu ou começou a trabalhar no chamado.
3.  **FECHADO (CLOSED)**: O problema foi resolvido ou o chamado cancelado.

### Prioridade
Define a ordem de atendimento:

1.  **BAIXA (LOW)**: Problemas cosméticos ou dúvidas simples.
2.  **MEDIA (MEDIUM)**: Problemas que afetam parcialmente o uso, sem parar o negócio. (Default se não informado).
3.  **ALTA (HIGH)**: Problemas críticos, sistema indisponível ou bloqueio de trabalho.

## Fluxo Básico de um Chamado

1.  **Criação**:
    -   O usuário envia Título, Descrição e Prioridade (opcional).
    -   O sistema gera um ID único.
    -   O status inicial é **ABERTO**.
    -   A data de criação é registrada.

2.  **Atualização**:
    -   Permitir alterar Título, Descrição, Prioridade e Status.
    -   A data de atualização deve ser renovada a cada alteração.

3.  **Transição de Status**:
    -   De **ABERTO** para **EM_ANDAMENTO**.
    -   De **EM_ANDAMENTO** para **FECHADO**.
    -   De **ABERTO** diretamente para **FECHADO** (ex: cancelamento).
    -   *Regra*: Um chamado **FECHADO** não pode ser reaberto (deve-se criar um novo).

4.  **Listagem e Filtros**:
    -   Deve ser possível listar todos os chamados.
    -   (Desejável) Filtrar por Status e Prioridade.

5.  **Exclusão**:
    -   (Opcional no MVP) Soft delete (marcar como deletado sem remover do banco) ou proibição de exclusão para manter histórico.
