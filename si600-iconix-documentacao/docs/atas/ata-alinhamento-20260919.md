# 📝 Ata de Reunião - [Data: 19/09/2026]

* **Tipo de Reunião:** Alinhamento Semanal
* **Data e Horário:** 19/09/2026 10h00 (1h30 de duração)
* **Local / Plataforma:** Google Meet
* **Moderador:** Matheus Vitório Figueiredo De Oliveira (Scrum Master)

---

## 👥 1. Participantes

* **Presentes:**
  * Gabriel Maciel Lourenço Martins
  * Hitallo Alves Teles Azevedo
  * Matheus Vitório Figueiredo De Oliveira
  * Nelson Modenez Neto
  * Otávio Marques Cruz
* **Ausentes (com justificativa):**
  * Carlos Alberto Sardanha Filho - Não apresentou justificativa.
  * Hans William Hamann - Não apresentou justificativa.
  * Matheus Ribeiro de Andrade - Não apresentou justificativa.

---

## 🎯 2. Pauta / Objetivos da Reunião

1. Alinhar sobre a escolha de tecnologias.
2. Alinhar sobre a escolha de tecnologias de QA.
3. Regras e configurações das branches.

---

## 💬 3. Principais Discussões e Decisões

### Tópico 1: Escolha de Tecnologias.
* **Discussão:** Avaliamos a utilização do React + Tauri para manter o sistema com suporte offline, além de fazê-lo em MonoRepo.
* **Decisão Tomada:** O PDV será em React + Tauri, banco de dados será Postgres e será usado o Google Cloud Storage para armazenamento das imagens dos produtos.
* **Dúvida em Aberta:** O catálogo online permite compra real ou só consulta a disponibilidade?
* **Resposta (25/09):** O catálogo será apenas para consultar disponibilidade e lógica de estoque, servindo inicialmente apenas para controle do dono da loja.

### Tópico 2: Alinhar sobre a escolha de tecnologias de QA.
* **Discussão:** Avaliar o uso de tecnologias de QA.
* **Decisão Tomada:** Para ferramentas de QA, serão usadas Vite, Link e Jest (back-end); O QA deverá priorizar por testes de integração e End-To-End sobre testes unitários; O QA definirá fluxos e cenários de testes bem documentados. 

### Tópico 3: Regras e configurações das Branches
* **Discussão:** Explicar ao time a forma que as branches estão configuradas e o fluxo de Merge Request do repositório
* **Decisão Tomada:** Haverão duas branches principais: QA (testes) e Main (produção); Para o Fluxo de MR, todo Merge Request de Branch deve ser criado para as duas branches principais. Caso o QA aprove, a Issue deverá ser movida para ready-for-review; Caso não, corrigir na branch da feature para novos testes.

---

## ✅ 4. Plano de Ação (Tarefas e Encaminhamentos)

| Tarefa / Ação | Responsável | Prazo | Status |
| :--- | :--- | :--- | :--- |
| Definir template de User Story | Matheus Ribeiro (PO) | 25/09/2026 | 📝 A Fazer |
| Configurar tecnologias de teste no repositório | Hitallo Azevedo (Dev) | 25/09/2026 | 📝 A Fazer |
| Criar documentações de ADRs QA e Tech | QA e Dev | 25/09/2026 | 📝 A Fazer |
| Configurar repositório de documentação | Matheus Figueiredo (SM) | 25/09/2026 | 📝 A Fazer |

---

## 📅 5. Próximo Encontro

* **Data:** 25/09/2026 às 14h00
* **Objetivo Previsto:** Repassar pelo repositório de documentação, Issue Board e criação das novas User Stories.

