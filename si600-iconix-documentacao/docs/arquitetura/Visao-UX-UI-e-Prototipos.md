# 🎨 Visão de UX/UI e Protótipos

* **Responsáveis por UX/UI:** **Otavio Marques Cruz**
* **Link do Projeto no Figma (Design & Dev Mode):** **https://www.figma.com/design/K7672Q7D3ff3ix0pUjexEh/Loja-ES?node-id=0-1&t=ujd06gcy79Q7OcLi-0**
* **Link do Protótipo Navegável:** **<< inserir o link real do protótipo navegável no Figma >>**
* **Última Atualização:** 01/10/2026

> **Escopo identificado nos anexos:** o protótipo disponível concentra-se no catálogo/vitrine online responsivo e no atendimento via WhatsApp. Os wireframes de cadastro/consulta de estoque e o PDV aparecem como cards de trabalho previstos, mas não há telas anexadas desses dois fluxos.

---

## 1. 🎯 Objetivos de Experiência do Usuário (UX)

O sistema deve permitir que a pequena loja do Sérgio divulgue seus produtos para além do atendimento exclusivamente presencial, oferecendo uma vitrine digital simples, clara e responsiva. A experiência deve reduzir o esforço para localizar produtos, visualizar disponibilidade, consultar preço e iniciar o atendimento com a loja pelo WhatsApp.

A interface segue uma abordagem **mobile-first**, com possibilidade de uso em computador e celular. O design prioriza clareza, navegação rápida, contraste adequado, espaços amplos e poucos elementos decorativos, mantendo uma estética acolhedora e funcional para compras do dia a dia.

### Personas principais

* **Persona 1 — Sérgio, lojista e principal usuário administrativo:** foco em divulgar os produtos, manter informações de preço e disponibilidade compreensíveis para o cliente, reduzir vendas perdidas por falta de informação e futuramente controlar estoque e vendas com menos dependência de anotações em caderno.
* **Persona 2 — Esposa do Sérgio, segunda usuária administrativa:** foco em acompanhar e atualizar produtos e vendas utilizando principalmente o computador. A interface precisa funcionar de forma consistente no desktop e no celular.
* **Persona 3 — Cliente usuário do catálogo, maior de 16 anos:** foco em encontrar produtos, consultar fotos, preços e disponibilidade, identificar promoções e iniciar rapidamente uma conversa com a loja pelo WhatsApp. O catálogo deve atender moradores de Cajamar e região e facilitar futuras entregas.

### Objetivos específicos de usabilidade

* Permitir localizar produtos por busca e categorias.
* Apresentar nome, imagem, preço, referência, descrição e status do produto de forma hierarquizada.
* Diferenciar claramente produtos disponíveis, promocionais e esgotados.
* Oferecer alternativas quando uma busca não retornar produtos.
* Direcionar o cliente para o WhatsApp com uma mensagem pré-formatada contendo o produto e sua referência.
* Preparar a integração futura com cadastro/consulta de estoque (#28) e PDV com baixa de estoque (#29).

---

## 2. 🗺️ Fluxo de Navegação (User Flow)

O fluxo principal prototipado é o do cliente no catálogo: **vitrine → busca/categoria → detalhes do produto → atendimento pelo WhatsApp**. O estado de produto esgotado também foi prototipado, com retorno à vitrine, sugestões disponíveis e possibilidade de aviso quando houver reposição.

```mermaid
flowchart TD
    Vitrine["Vitrine / Catálogo Online"] --> Busca["Busca ou filtro por categoria"]
    Busca --> Resultados["Resultados da categoria / busca"]
    Resultados --> Detalhes["Detalhes do produto disponível"]
    Resultados --> Vazio["Estado vazio: nenhum produto"]
    Vazio -->|Limpar busca / ver categorias| Vitrine
    Vitrine --> Esgotado["Detalhes do produto esgotado"]
    Esgotado -->|Voltar para a vitrine| Vitrine
    Esgotado -->|Sugestões disponíveis| Detalhes
    Esgotado -->|Avise-me quando chegar| WhatsApp["Contato com a Loja ES"]
    Detalhes --> Atendimento["Iniciar atendimento"]
    Atendimento -->|Mensagem pré-formatada| WhatsApp
    Atendimento -->|Copiar referência| Detalhes
```

### Encadeamento dos cards de design

```mermaid
flowchart LR
    DesignSystem["#31 — Design System base"] --> Catalogo["#30 — Vitrine / Catálogo responsivo"]
    Cadastro["#28 — Cadastro e consulta de estoque"] --> Catalogo
    PDV["#29 — Registro de venda rápida / PDV"] --> Estoque["Baixa e atualização do estoque"]
    Estoque --> Catalogo
```

* O card **#30** corresponde às telas do catálogo presentes nos anexos.
* Os cards **#28** e **#29** representam fluxos previstos para a segunda entrega e ainda não possuem capturas anexadas.
* O card **#31** orienta a linguagem visual utilizada no catálogo.

---

## 3. 📱 Telas Principais do Sistema

As telas abaixo foram identificadas nos anexos do protótipo do catálogo. Os links do Figma ainda não foram fornecidos.

### 3.1 Vitrine / Catálogo Online responsivo

* **Objetivo:** Exibir produtos em destaque, categorias, busca, promoções e informações gerais da loja em uma interface adaptável a celular e desktop.
* **Card relacionado:** #30 — Desenhar a Vitrine/Catálogo Online responsivo.
* **Link direto no Figma:** **<< inserir link do frame da vitrine >>**

> 🖼️ **Prints anexados:** `Loja-ES-Catalogo-de-Produtos-2x-13.jpg` e `Loja-ES-Catalogo-de-Produtos-14.jpg`

![Tela do Catálogo](Loja-ES-Catalogo-de-Produtos-2x-13.jpg)

A tela apresenta a marca Loja ES, campo de busca, filtros por categoria, destaques da semana, cards com imagem/nome/preço e navegação inferior.

### 3.2 Resultados por categoria e estado vazio

* **Objetivo:** Permitir filtrar produtos, visualizar a quantidade de resultados e recuperar a navegação quando nenhum produto for encontrado.
* **Card relacionado:** #30.
* **Link direto no Figma:** **<< inserir link dos frames de resultados e estado vazio >>**

> 🖼️ **Prints anexados:** `Loja-ES-Eletronicos-Filtrados-2x-7.jpg`, `Loja-ES-Nenhum-Produto-Encontrado-2x-3.jpg` e respectivas versões menores.

![Resultados filtrados](Loja-ES-Eletronicos-Filtrados-2x-7.jpg)

![Estado vazio](Loja-ES-Nenhum-Produto-Encontrado-2x-3.jpg)

### 3.3 Detalhes do Produto — disponível

* **Objetivo:** Apresentar imagem, categoria, referência, preço, promoção, descrição, garantia, retirada/pronta entrega e ação para iniciar atendimento.
* **Card relacionado:** #30.
* **Link direto no Figma:** **<< inserir link dos frames de detalhes >>**

> 🖼️ **Prints anexados:** `Loja-ES-Detalhe-do-Produto_-Relogio-Simples-2x-11.jpg` e `Loja-ES-Detalhe_-Caixinha-de-Som-BT-Promocao-2x-9.jpg`.

![Detalhes do produto](Loja-ES-Detalhe-do-Produto_-Relogio-Simples-2x-11.jpg)

### 3.4 Detalhes do Produto — esgotado

* **Objetivo:** Informar indisponibilidade sem ocultar o produto, oferecer alternativas e permitir que o cliente solicite aviso quando houver reposição.
* **Card relacionado:** #30, com dependência futura do estoque do card #28.
* **Link direto no Figma:** **<< inserir link do frame de produto indisponível >>**

> 🖼️ **Print anexado:** `Loja-ES-Produto-Indisponivel_-Casaco-de-La-2x.jpg`

![Produto indisponível](Loja-ES-Produto-Indisponivel_-Casaco-de-La-2x.jpg)

### 3.5 Iniciar Atendimento via WhatsApp

* **Objetivo:** Abrir o atendimento com uma mensagem pré-formatada contendo o nome e a referência do produto, além de permitir copiar o código e consultar o horário de atendimento.
* **Card relacionado:** #30.
* **Link direto no Figma:** **<< inserir link do frame de atendimento >>**

> 🖼️ **Print anexado:** `Loja-ES-Iniciar-Atendimento-Pos-CTA-2x-5.jpg`

![Iniciar atendimento](Loja-ES-Iniciar-Atendimento-Pos-CTA-2x-5.jpg)

### 3.6 Cadastro e consulta de estoque — previsto

* **Objetivo:** Cadastrar produtos e consultar sua disponibilidade, preço, foto e demais informações necessárias para alimentar o catálogo.
* **Card relacionado:** #28 — Criar Wireframe de baixa fidelidade do Cadastro e Consulta de Estoque.
* **Link direto no Figma:** **<< ainda não fornecido >>**
* **Print:** **<< ainda não anexado >>**

### 3.7 Registro de Venda Rápida / PDV — previsto

* **Objetivo:** Registrar uma venda presencial e realizar a baixa automática no estoque, com possibilidade de uso de leitor de código de barras.
* **Card relacionado:** #29 — Prototipar tela de Registro de Venda Rápida (PDV simples com baixa de estoque).
* **Link direto no Figma:** **<< ainda não fornecido >>**
* **Print:** **<< ainda não anexado >>**

### 3.8 Autenticação e Login — não identificado nos anexos

* **Objetivo previsto:** Controlar o acesso dos usuários administrativos, especialmente Sérgio e sua esposa.
* **Status:** Não há tela de login/autenticação entre os anexos recebidos; não preencher detalhes visuais sem evidência.
* **Link direto no Figma:** **<< não fornecido >>**
* **Print:** **<< não anexado >>**

---

## 4. 🎨 Guia de Estilos e Design Tokens

As diretrizes abaixo foram extraídas do anexo `DESIGN.md` e ajustadas para refletir o protótipo Loja ES. Elas substituem a paleta genérica azul/verde do modelo original.

### Identidade visual

A linguagem visual busca transmitir uma experiência de comércio local acolhedora, funcional e confiável. O estilo combina minimalismo com calor visual, usando espaços amplos, divisões finas e pontos de destaque em amarelo/âmbar. A interface evita excesso de sombras, elementos decorativos e aparência corporativa fria.

### Paleta de Cores

| Token | Valor | Uso |
| :---- | :---- | :---- |
| Primária / Accent | `#FFD700` | Botões principais, destaques, promoções, status e chamadas de ação |
| Primária escura | `#705D00` | Texto/ícones associados à primária e elementos de identidade |
| Texto principal | `#1F2937` / `#1A1C1C` | Títulos, preços e textos de alta ênfase |
| Texto secundário | `#6B7280` / `#4D4732` | Metadados, SKUs, descrições auxiliares e labels secundários |
| Fundo base | `#FAFAFA` / `#F9F9F9` | Canvas principal das páginas |
| Superfície | `#FFFFFF` | Cards, campos, modais e áreas de conteúdo |
| Bordas | `#E5E7EB` / `#D0C6AB` | Divisórias, campos e contornos de baixa ênfase |
| Secundária | `#555F6F` | Elementos secundários e componentes auxiliares |
| Container secundário | `#D6E0F3` | Áreas auxiliares e estados suaves |
| Erro | `#BA1A1A` | Erros, alertas e ações destrutivas |
| Container de erro | `#FFDAD6` | Fundo para mensagens de erro |

### Tipografia

* **Família da fonte:** `Plus Jakarta Sans`.
* **Display grande:** 40px, peso 700, line-height 48px; no mobile, 30px / 38px.
* **Headline grande:** 28px, peso 700, line-height 36px.
* **Headline médio:** 22px, peso 600, line-height 30px.
* **Headline pequeno:** 18px, peso 600, line-height 26px.
* **Texto grande:** 16px, peso 400, line-height 24px.
* **Texto médio:** 14px, peso 400, line-height 20px.
* **Texto pequeno:** 12px, peso 400, line-height 18px.
* **Labels:** 14px ou 12px, peso 600, conforme a hierarquia.

### Layout, espaçamento e responsividade

* **Desktop (a partir de 1024px):** grid fluido de 12 colunas, gutters de 24px e margens de 32px.
* **Tablet (768px a 1023px):** grid de 8 colunas, gutters de 16px e margens de 24px.
* **Mobile (abaixo de 768px):** grid de 4 colunas, gutters de 12px e margens de 16px.
* **Container máximo:** 1200px.
* **Ritmo vertical:** escala principal de 8px, com incrementos de 4px para elementos compactos.
* **Espaçamento nomeado:** de `0.25rem` a `4rem`, com gutters mobile de `1rem` e desktop de `1.5rem`.

### Bordas, formas e elevação

* **Inputs, botões e badges:** raio de 4px.
* **Cards de produto e modais:** raio de 8px.
* **Pills/status:** formato totalmente arredondado reservado para indicadores contextuais, como “Em estoque” e “Aberto agora”.
* **Elevação:** abordagem predominantemente plana, com bordas de 1px e sombra muito suave apenas em modais, menus e gavetas.
* **Sombra de separação:** `0 4px 12px rgba(0, 0, 0, 0.04)`.

### Componentes Base

* **Biblioteca / Framework UI adotado:** **<< não informado nos anexos >>**. O `DESIGN.md` define tokens e componentes visuais, mas não informa se a implementação utilizará Tailwind CSS, shadcn/ui, Material UI ou outra biblioteca.
* **Ícones:** **<< não informado nos anexos >>**. Os prints apresentam ícones de busca, perfil, categorias, carrinho, mensagens e status, mas a biblioteca utilizada não foi especificada.
* **Botão primário:** fundo `#FFD700`, texto `#1F2937`, peso 600, sem sombra; hover sugerido em `#F5CE00` e estado ativo com leve redução (`scale(0.98)`).
* **Botão secundário:** fundo `#1F2937`, texto branco; hover `#374151`.
* **Botão outline/flat:** fundo branco, borda `#E5E7EB`, texto `#1F2937`; hover com fundo `#FAFAFA`.
* **Cards de produto:** fundo branco, borda `#E5E7EB`, padding interno de 16px e imagem com fundo `#FAFAFA`.
* **Campos de entrada:** fundo branco, borda `#E5E7EB`, raio de 4px, placeholder `#9CA3AF`; foco com borda de `1.5px` em `#1F2937` ou `#FFD700`.
* **Chips de categoria:** estado padrão branco com borda; estado selecionado em `#FFD700` com texto `#1F2937`.
* **Barra de status da loja:** faixa superior em `#FFD700` para comunicar horário, retirada local ou região de entrega.
* **Seletor de quantidade:** controle compacto de três segmentos (`-`, quantidade, `+`) com borda de 1px.

---

## Pendências para completar

* Nomes dos integrantes responsáveis por UX/UI.
* Link do projeto do Figma em modo Design/Dev Mode.
* Link do protótipo navegável.
* Links individuais dos frames da vitrine, catálogo, detalhes, produto esgotado e atendimento.
* Prints do wireframe #28 de estoque e da tela #29 de PDV.
* Definição da tela de login/autenticação, caso ela faça parte do escopo atual.
* Biblioteca de componentes e biblioteca de ícones adotadas no desenvolvimento.
* Confirmação do número do WhatsApp e horário de atendimento exibidos no protótipo.
