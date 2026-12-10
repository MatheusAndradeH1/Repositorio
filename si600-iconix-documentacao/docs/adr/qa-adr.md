# ADR-001: Stack de Testes e Qualidade (QA)

* **Status:** Definida
* **Data:** 29/09/2026
* **Autores:** Gabriel Maciel (QA)

---

## 1. Contexto

O QA do time definiu que a estratégia de testes deste projeto deve priorizar integração e ponta a ponta (E2E) sobre testes unitários isolados, a complexidade real do projeto está na comunicação entre componentes (PDV offline <-> pdv-local-api <-> backend central <-> object storage), não em lógica de negócio pura. 

Foi levado em consideração:

* Porblema: Formalizar o test runner e as bibliotecas de teste já em uso, para não haver dúvida ou duplicação de ferramentas equivalentes, e escolher as ferramentas ainda em aberto para integração com banco/storage reais e para E2E.
* Restrições: tamanho do time, sprints curtas e a stack geral do projeto já definida (Node/TypeScript, NestJS, React, Tauri, PostgreSQL, GCS via endpoint S3-compatible).

---

## 2. Direcionadores da Decisão

* **Produtividade / Curva de Aprendizado:** reaproveitar o que o time já escolheu (Vitest, oxlint) em vez de introduzir uma segunda ferramenta equivalente só por convenção de mercado.
* **Consistência:** um único test runner em todos os apps do monorepo, independente de ser NestJS (`backend`, `pdv-local-api`) ou Vite/React (`pdv`, `erp`, `catalog`).
* **Compatibilidade e Fidelidade ao Comportamento Real:** testes de integração precisam rodar contra Postgres e o object storage S3-compatible de verdade, não apenas em memória ou com mocks.
* **Custo & Disponibilidade:** o time já mantém um `docker-compose.yml` com Postgres e MinIO gratuitos para desenvolvimento local; evitar introduzir ferramentas que exijam infraestrutura adicional.
* **Funcionalidades Específicas:** suporte a mock de IPC do Tauri (`@tauri-apps/api/mocks`), suporte a upload multipart em teste de integração (já em uso em `products.e2e-spec.ts`), suporte a simulação de rede/offline (relevante para os fluxos do PDV).

---

## 3. Alternativas Consideradas

### Opção 1: Test runner — Jest
* **Prós:**
  * Padrão de mercado mais popular para Node/NestJS
  * Grande ecossistema e muita documentação/exemplos prontos (inclusive nos tutoriais oficiais do NestJS)
* **Contras:**
  * O time já adotou Vitest em 100% dos apps (configuração já existe em todos os 5)
  * Migrar significaria reescrever a suíte existente e manter dois executores de teste (Jest no backend + Vitest no frontend) sem ganho real

### Opção 2: Test runner — Vitest (manter o que já existe)
* **Prós:**
  * Já configurado em todos os apps (`vitest.config.ts` + `vitest.config.e2e.ts`)
  * API compatível com a do Jest (facilita reaproveitar exemplos e conhecimento)
  * Mais rápido (usa esbuild/Vite) e já integrado ao ecossistema Vite dos três frontends
  * `@nestjs/testing` funciona igual com os dois, não há perda de funcionalidade no lado NestJS
* **Contras:**
  * Ecossistema um pouco menor que o do Jest para casos muito específicos (raramente relevante na prática deste projeto)

### Opção 3: Ambiente de integração — Testcontainers
* **Prós:**
  * Cria containers isolados por execução de teste, sem interferir com serviços de desenvolvimento
  * API madura para Node (`@testcontainers/postgresql`, etc.)
* **Contras:**
  * Mais uma peça de infraestrutura para o time gerenciar e depurar
  * Redundante com o `docker-compose.yml` que o time já mantém e já usa em desenvolvimento

### Opção 4: Ambiente de integração — `services` do GitLab CI reaproveitando o `docker-compose.yml` existente
* **Prós:**
  * Reaproveita as mesmas imagens já usadas em dev (`postgres:17-alpine`, `quay.io/minio/minio`)
  * `services:` é suporte nativo do GitLab CI, sem exigir Docker-in-Docker
  * Mais simples de configurar e depurar para um time pequeno
* **Contras:**
  * Menos isolamento entre execuções do que Testcontainers, mitigável com limpeza de dados entre testes (padrão já usado em `products.e2e-spec.ts`, que remove no `afterEach` os produtos criados)

### Opção 5: E2E web — Cypress
* **Prós:** boa experiência de depuração visual, popular
* **Contras:** modelo de execução mais pesado; suporte a múltiplas abas/origens mais limitado, relevante se o fluxo de catálogo→checkout externo vier a existir

### Opção 6: E2E web — Playwright
* **Prós:** mais rápido em CI headless, suporta múltiplos browsers, facilita simular condições de rede (útil para os fluxos de offline do PDV, mesmo testando primeiro só a versão web)
* **Contras:** comunidade um pouco menor que a do Cypress (diferença pequena hoje)

### Opção 7: E2E do PDV desktop — testar só a versão web do PDV (sem Tauri)
* **Prós:** reaproveita o mesmo Playwright do restante do E2E web, setup mais simples
* **Contras:** não valida o app empacotado de verdade, não cobre o sidecar do `pdv-local-api`, o IPC nativo, nem o comportamento real de instalação/atualização, que é justamente onde está o risco do PDV

### Opção 8: E2E do PDV desktop — `tauri-driver` + WebdriverIO
* **Prós:** testa o binário real, incluindo a subida do sidecar e o SQLite local
* **Contras:** mais lento e mais frágil (setup de Rust + WebDriver no runner), maior custo de manutenção

---

## 4. Decisão Escolhida

> **Decisão:** Formalizamos **Vitest** como test runner único (unitário e integração) em todos os apps do monorepo; usamos Postgres e MinIO reais, reaproveitando o `docker-compose.yml` já existente, para os testes de integração; adotamos **Playwright** para E2E web (`erp` e `catalog`) e **`tauri-driver` + WebdriverIO** como smoke test do PDV empacotado; adotamos **MSW** para mock de API nos testes de componente dos frontends.

### Detalhamento da Stack de Testes:
* **Unitário:** Vitest (`*.spec.ts`) + `@nestjs/testing` (`backend`, `pdv-local-api`) · React Testing Library + `@testing-library/user-event` + jsdom (`pdv`, `erp`, `catalog`)
* **Integração:** Vitest (`*.e2e-spec.ts`) + Supertest, executado contra Postgres 17 e MinIO reais 
* **Mock de API (frontend):** MSW, a adicionar em `erp` e `catalog` quando passarem a consumir o backend
* **Ponte Tauri:** `mockIPC` de `@tauri-apps/api/mocks` para testes de componente que chamam `invoke()`
* **E2E web:** Playwright, está pendente até o momento
* **E2E desktop:** `tauri-driver` + WebdriverIO, a adicionar, escopo restrito a smoke test dos fluxos P0
* **Lint:** oxlint
* **Validação de entrada:** `class-validator` + `class-transformer` sob `ValidationPipe({ whitelist: true, forbidNonWhitelisted: true, transform: true })`

---

## 5. Pontos positivos

* **Uma única ferramenta de teste** (Vitest) em todo o monorepo reduz a manutenção de configuração
* **Fidelidade:** testar contra Postgres/MinIO reais captura bugs que testes com mocks não capturam, é essencial para as regras de estoque negativo e sincronização offline
* **Sem infraestrutura duplicada:** reaproveitar o `docker-compose.yml` já existente

---

## 6. Referências e Links Úteis

* `Documentação do projeto`: Avaliar as documentações adotadas até agora
* https://vitest.dev
* https://playwright.dev
* https://v2.tauri.app/develop/tests/ 
* https://mswjs.io 