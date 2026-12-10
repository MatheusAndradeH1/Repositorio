# ADR-000: [Título Curto e Claro da Decisão]

* **Status:** [Proposta | Aceita | Rejeitada | Substituída por ADR-XXX]
* **Data:** AAAA-MM-DD
* **Autores:** [Nome dos Integrantes]
* **Decisores:** [Nome das pessoas envolvidas na decisão]

---

## 1. Contexto e Problema

Descreva o contexto do projeto, os requisitos (funcionais e não funcionais) e os desafios que motivaram esta decisão.

* Qual é o problema ou necessidade técnica que estamos tentando resolver?
* Quais restrições (tempo, custo, infraestrutura, experiência do time) devem ser consideradas?

> *Exemplo: "Precisamos definir a stack base do projeto que suporte operação de PDV offline, catálogo centralizado e backend escalável com baixo custo de infraestrutura..."*

---

## 2. Direcionadores da Decisão

Liste os principais critérios e fatores determinantes para avaliar as opções:

* **Produtividade / Curva de Aprendizado:** Reuso de conhecimento da equipe e facilidade de manutenção.
* **Consistência:** Unificação de linguagem entre frontend e backend (ex: TypeScript em ambos).
* **Compatibilidade e Estabilidade:** Funcionamento offline e consistência de execução em diferentes ambientes (ex: evitar quebras por versões de navegadores).
* **Custo & Disponibilidade:** Uso de camadas gratuitas (free tier) e ferramentas open source.
* **Funcionalidades Específicas:** Suporte a busca em texto (Full Text Search), persistência local vs remota, etc.

---

## 3. Alternativas Consideradas

Apresente as principais opções avaliadas antes da tomada de decisão:

### Opção 1: [Nome da Opção 1]
* **Prós:**
  * Vantagem 1
  * Vantagem 2
* **Contras:**
  * Desvantagem 1
  * Desvantagem 2

### Opção 2: [Nome da Opção 2]
* **Prós:**
  * Vantagem 1
  * Vantagem 2
* **Contras:**
  * Desvantagem 1
  * Desvantagem 2

---

## 4. Decisão Escolhida

Declare de forma direta e inequívoca qual solução foi escolhida e a justificativa central.

> **Decisão:** Escolhemos utilizar **[Tecnologia/Abordagem]** para **[Finalidade]**.

### Detalhamento da Stack / Solução:
* **Linguagem:** TypeScript (compartilhamento de tipos/interfaces entre frontend e backend).
* **Frontend / Desktop (PDV):** React + Tauri (consistência de runtime agnóstico a navegadores do SO).
* **Frontend Web (ERP / Catálogo):** React.js (deploy web remoto simplificado).
* **Backend:** Node.js com NestJS (arquitetura opinativa, modularidade e robustez).
* **Banco de Dados:** [ex: PostgreSQL] (relacional, open source, suporte nativo a Full-Text Search).
* **Armazenamento de Arquivos / Imagens:** Google Cloud Storage (GCS - free tier de 5GB).
* **Estratégia de Execução:** Offline-first no servidor/PDV local com sincronização para servidor central remoto.

---

## 5. Consequências e Trade-offs

Avalie os impactos positivos e os desafios trazidos pela decisão tomada:

### Impactos Positivos (Ganhos):
* ✅ **Garantia de Tipagem:** Verificação estática em CI/CD reduzindo bugs em runtime.
* ✅ **Consistência no PDV:** Tauri isola a aplicação de inconsistências e atualizações automáticas de navegadores locais.
* ✅ **Velocidade de Desenvolvimento:** Ecossistema rico, reaproveitamento de componentes web no desktop e vasta documentação.
* ✅ **Custo Zero Inicial:** Uso de banco open source e camada gratuita do GCS.

### Pontos de Atenção / Desvantagens (Mitigações):
* ⚠️ **Processo de Atualização Desktop:** Aplicações Tauri exigem estratégia de distribuição/atualização de binários (ao contrário da web pura).
* ⚠️ **Sincronização Offline-First:** Necessidade de planejar o modelo de sincronização de dados entre a base local e remota.

---

## 6. Referências e Links Úteis
