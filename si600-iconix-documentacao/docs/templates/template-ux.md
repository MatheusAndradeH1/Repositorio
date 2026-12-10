# 🎨 Visão de UX/UI e Protótipos

* **Responsáveis por UX/UI:** [Nome dos Integrantes]
* **Link do Projeto no Figma (Design & Dev Mode):** [Abrir Projeto no Figma](https://figma.com/...)
* **Link do Protótipo Navegável:** [Testar Protótipo Interativo](https://figma.com/proto/...)
* **Última Atualização:** DD/MM/AAAA

---

## 1. 🎯 Objetivos de Experiência do Usuário (UX)

Descreva resumidamente os objetivos de usabilidade e as personas principais do sistema.

* **Persona 1 (Ex: Operador de Caixa):** Foco em agilidade, navegação rápida por teclado e funcionamento offline no PDV.
* **Persona 2 (Ex: Administrador/Gerente):** Foco em visão consolidada de estoque, relatórios e facilidade na busca de produtos.

---

## 2. 🗺️ Fluxo de Navegação (User Flow)

Fluxo simplificado da jornada do usuário entre as telas do sistema:

```mermaid
flowchart TD
    Login["Tela de Login / Autenticação"] --> Escolha{"Perfil do Usuário"}
    
    Escolha -->|"Operador de Caixa"| PDV["PDV Desktop (Tauri)"]
    Escolha -->|"Administrador / Gerente"| Dashboard["Painel Administrativo (Web)"]
    
    PDV --> BuscaProduto["Busca Rápida de Produtos"]
    BuscaProduto --> Carrinho["Adicionar Itens à Venda"]
    Carrinho --> Pagamento["Finalização & Pagamento"]
    
    Dashboard --> Catalogo["Catálogo & Gestão de Produtos"]
    Dashboard --> Relatorios["Relatórios de Vendas"]
```

---

## 3. 📱 Telas Principais do Sistema

Abaixo estão as capturas estáticas das telas principais projetadas no Figma:

### 3.1 Ponto de Venda (PDV - Desktop / Tauri)
* **Objetivo:** Operação de caixa com suporte a teclado numérico e busca rápida.
* **Link direto no Figma:** [Abrir Frame do PDV](https://figma.com/...)

> 🖼️ *Insira o print da tela aqui:*  
> `![Tela do PDV](caminho-da-imagem.png)`

---

### 3.2 Catálogo e Gestão de Produtos (Web)
* **Objetivo:** Listagem de produtos, busca com Full-Text Search e visualização de imagens via GCS.
* **Link direto no Figma:** [Abrir Frame do Catálogo](https://figma.com/...)

> 🖼️ *Insira o print da tela aqui:*  
> `![Tela do Catálogo](caminho-da-imagem.png)`

---

### 3.3 Autenticação e Login
* **Objetivo:** Acesso seguro com controle de permissões por perfil.
* **Link direto no Figma:** [Abrir Frame de Login](https://figma.com/...)

> 🖼️ *Insira o print da tela aqui:*  
> `![Tela de Login](caminho-da-imagem.png)`

---

## 4. 🎨 Guia de Estilos e Design Tokens

Diretrizes visuais para guiar o desenvolvimento do frontend no React:

### Paleta de Cores
* **Cor Primária:** `#1E40AF` (Azul principal - botões de ação e destaques)
* **Cor Secundária:** `#10B981` (Verde - confirmações, sucesso e checkout)
* **Cor de Alerta/Erro:** `#EF4444` (Vermelho - cancelamentos e erros)
* **Fundo (Background):** `#F3F4F6` (Cinza claro para contraste suave)
* **Texto Principal:** `#111827` (Quase preto para leitura)

### Tipografia
* **Família da Fonte:** `Inter`, `Roboto` ou sistema nativo (`sans-serif`)
* **Hierarquia:**
  * Título H1: 24px / Semi-Bold
  * Título H2: 18px / Medium
  * Corpo de Texto: 14px / Regular
  * Legendas / Labels: 12px / Regular

### Componentes Base
* **Biblioteca / Framework UI Adotado:** [Ex: Tailwind CSS / Shadcn/ui / Ant Design / Material UI]
* **Ícones:** [Ex: Lucide React / Heroicons / React Icons]

