# 📋 Planejamento e Acompanhamento - Sprint [X]

* **Período:** DD/MM/AAAA a DD/MM/AAAA
* **Sprint Goal (Objetivo da Sprint):** [Definição clara em 1 ou 2 frases do objetivo principal a ser atingido nesta sprint]
* **Responsável pelo Fechamento:** [Nome do Integrante]

---

## 1. 🎯 Escopo da Sprint (Sprint Backlog)

Relação das Histórias de Usuário (US) e tarefas técnicas prioritárias selecionadas para esta sprint.

| ID | Item / História de Usuário | Responsável | Estimativa / Peso | Status Inicial |
| :--- | :--- | :--- | :--- | :--- |
| `US-001` | Autenticação e Login de Usuário | [Nome] | Média | 📝 A Fazer |
| `US-002` | Cadastro e Listagem de Produtos | [Nome] | Alta | 📝 A Fazer |
| `TECH-01`| Setup do NestJS e Conexão com Banco | [Nome] | Baixa | 📝 A Fazer |
| `TECH-02`| Configuração do Tauri + React para PDV | [Nome] | Média | 📝 A Fazer |

---

## 2. 📅 Marcos e Cronograma Interno

Principais entregas intermediárias para evitar acúmulo no final da sprint.

* **Semana 1 (DD/MM):** Definição de arquitetura, banco configurado e início das telas.
* **Semana 2 (DD/MM):** Integração backend-frontend e validação do fluxo principal.
* **Fechamento (DD/MM):** Testes, congelamento de código (code freeze) e documentação da entrega.

---

## 3. 📊 Acompanhamento de Execução

Quadro simples de acompanhamento do progresso das tarefas durante as reuniões/semanas.

| Item | Responsável | Status Atual | Branch / PR Relacionado | Observações / Bloqueios |
| :--- | :--- | :--- | :--- | :--- |
| `US-001` | [Nome] | Concluído | `feature/us01-auth` | Merge realizado na main |
| `US-002` | [Nome] | Em Progresso | `feature/us02-produtos` | Aguardando endpoints do backend |
| `TECH-01`| [Nome] | Concluído | `tech/setup-backend` | Migrations rodando com sucesso |
| `TECH-02`| [Nome] | Em Progresso | `tech/setup-tauri` | Build desktop validado no Linux/Windows |

---

## 4. 🚧 Riscos e Bloqueios Identificados

* **Risco/Bloqueio 1:** [Ex: Dificuldade na configuração do build do Tauri em ambiente Windows]  
  * *Ação de Mitigação:* Alinhar com [Nome] para pareamento no dia DD/MM.
* **Risco/Bloqueio 2:** [Ex: Atraso na modelagem de dados de produtos]  
  * *Ação de Mitigação:* Criar mock inicial da API para não travar o frontend.

