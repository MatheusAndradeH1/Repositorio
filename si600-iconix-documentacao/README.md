# 📚 Documentação do Projeto - Grupo Iconix (SI600)

Repositório de documentação do **Grupo A (Iconix)**, desenvolvido para a disciplina **SI600A** - **Projeto Integrador**.

Este repositório é dedicado exclusivamente ao armazenamento, versionamento e organização dos artefatos de documentação do projeto, incluindo requisitos, atas de reuniões, decisões arquiteturais e entregas organizadas por **Sprints**.

---

## 🔗 Repositório da Aplicação

> O código, branches de desenvolvimento e testes da aplicação estão no repositório de código:
> **[si600-iconix](https://gitlab.unicamp.br/si600-2026/turma-a/grupo-a/iconix/-/tree/main)**


---

## 🚀 Organização por Sprints

O desenvolvimento do projeto é estruturado em **duas Sprints principais**:

```mermaid
flowchart LR
    subgraph S1["Sprint 1"]
        A1["Planejamento & Requisitos"] --> A2["Histórias de Usuário (USs)"]
        A2 --> A3["Decisões Iniciais (ADRs) & Arquitetura"]
        A3 --> A4["Entrega / MVP Inicial"]
    end

    subgraph S2["Sprint 2"]
        B1["Refinamento de Requisitos"] --> B2["Implementação de Novas Features"]
        B2 --> B3["Ajustes de Arquitetura & Testes"]
        B3 --> B4["Entrega Final do Projeto"]
    end

    S1 --> S2
```

* **Sprint 1**: Definição da ideia, levantamento de requisitos iniciais, arquitetura base e entrega do MVP ao cliente.
* **Sprint 2**: Evolução das funcionalidades, refinamentos técnicos, melhorias e consolidação final do projeto.

---

## 📂 Estrutura de Pastas do Repositório

A documentação está organizada da seguinte maneira:

```text
.
├── README.md
└── docs/
    ├── sprints/
    │   ├── sprint-1/             # Planejamento, escopo e fechamento da Sprint 1
    │   └── sprint-2/             # Planejamento, escopo e fechamento da Sprint 2
    ├── user-stories/             # Histórias de Usuário (US) e critérios de aceitação
    ├── adr/                      # Architecture Decision Records
    ├── arquitetura/              # Diagramas de arquitetura, fluxo e visão geral do sistema
    ├── atas/                     # Atas e anotações das reuniões de alinhamento
    └── templates/                # Modelos padronizados de US, ADR e Ata
```

---

## 📑 Principais Tipos de Documentos

### 1. Histórias de Usuário (User Stories - US)
* Local: `docs/user-stories/`
* Descrevem as funcionalidades pela perspectiva do usuário com seus respectivos **critérios de aceitação**.

### 2. Decisões de Arquitetura (ADRs)
* Local: `docs/adr/`
* Registros rápidos sobre decisões técnicas importantes tomadas pelo time (ex: escolha de banco de dados, biblioteca de componentes, autenticação, etc.).
* Formato: **Contexto**, **Decisão**, **Status** e **Consequências**.

### 3. Arquitetura e Visão Técnica
* Local: `docs/arquitetura/`
* Diagramas simples de blocos/componentes, modelo de dados (MER/DER) e fluxo principal da aplicação.

### 4. Atas de Reuniões
* Local: `docs/atas/`
* Registros breves de alinhamentos do grupo: data, pauta, participantes (quem não participou), decisões tomadas e divisão de tarefas da semana.

---

## 👥 Integrantes do Grupo Iconix

| Nome | RA | Papel / Responsabilidade |
| :--- | :--- | :--- |
| *Matheus Vitório Figueiredo De Oliveira* | *194774* | *Scrum Master (SM)* |
| *Matheus Riberio De Andrade* | *221534* | *Product Owner (PO)* |
| *Otávio Marques Cruz* | *281443* | *User Experience (UX)* |
| *Gabriel Maciel Lourenço Martins* | *253211* | *Quality Assurance (QA)* |
| *Hitallo Alves Teles Azevedo* | *196454* | *Desenvolvedor Back-end (Dev)* |
| *Nelson Modenez Neto* | *196220* | *Desenvolvedor Back-end (Dev)* |
| *Hans William Hamann* | *246507* | *Desenvolvedor Front-end (Dev)* |
| *Carlos Alberto Sardenha Filho* | *173888* | *Desenvolvedor Front-end (Dev)* |
