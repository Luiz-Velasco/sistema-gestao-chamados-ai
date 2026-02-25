# Auditoria Técnica

## Contexto do Projeto

Este documento apresenta a auditoria técnica realizada no MVP do Sistema de Gestão de Chamados, desenvolvido em Java com Spring Boot, com base na arquitetura definida na Aula 1 da disciplina e documentada na pasta `.ai/`.

O objetivo desta auditoria foi identificar problemas arquiteturais, de qualidade de código e de sustentabilidade, **sem alterar o código-fonte**, utilizando o Antigravity como agente de análise.

---

## Prompt de Avaliação Técnica (Auditoria)

```
Aja como um Engenheiro de Software Sênior.

Contexto:
- Sistema de Gestão de Chamados desenvolvido em Java com Spring Boot.
- Arquitetura oficial documentada na pasta .ai/ (architecture.md, standards.md, tech-stack.md e business-rules.md).
- MVP implementado na Parte 2 do projeto.

Tarefas:
1. Analise a base de código localizada em src/.
2. Utilize os documentos da pasta .ai/ como fonte oficial da arquitetura.
3. Avalie o projeto com foco em:
   - Princípios SOLID
   - Separação de responsabilidades
   - Acoplamento entre camadas
   - Uso correto de Controllers e Services
   - Tratamento de erros
   - Segurança básica
   - Sustentabilidade e manutenibilidade

Restrições:
- Não altere nenhum arquivo de código.
- Não implemente novas funcionalidades.
- Apenas analise e identifique problemas técnicos e arquiteturais.

Entrega esperada:
- Relatório técnico com problemas encontrados, localização e princípios violados.
```

---

## Relatório de Problemas Encontrados

### Escopo da Análise

A análise foi realizada focando exclusivamente nas camadas de **Controller** (`TicketController.java`) e **Service** (`TicketService.java`), utilizando os documentos da pasta `.ai/` como fonte oficial da verdade arquitetural.

---

### 1. Atualização Irrestrita de Status e Furo na Regra de Negócio

* **Onde ocorre:** `TicketService.java` (`updateTicket`)
* **Problema:** Permite transições inválidas de status e alteração de chamados fechados.
* **Princípios violados:**

  * Regra de Negócio
  * Encapsulamento (DDD)

---

### 2. Uso de Exceções Genéricas (`RuntimeException`)

* **Onde ocorre:** `getTicketById`, `updateTicket`
* **Problema:** Dificulta o correto mapeamento de erros HTTP.
* **Princípios violados:** Arquitetura e Clean Code

---

### 3. Ausência de Tratamento Global de Erros

* **Problema:** Falta de `@ControllerAdvice`, podendo causar vazamento de detalhes internos.
* **Princípios violados:** Decisões arquiteturais e segurança

---

### 4. Responsabilidade de Mapeamento no Service

* **Problema:** Conversão DTO ↔ Entity dentro do Service.
* **Princípio violado:** SRP (SOLID)

---

### 5. Acoplamento Direto na Criação de Entidades

* **Problema:** Estado inicial do Ticket definido no Service, não na entidade.
* **Princípios violados:** Encapsulamento e sustentabilidade do domínio
