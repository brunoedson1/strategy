# ⚙️ Padrão Strategy – Relatório Financeiro

Este projeto demonstra a aplicação do **padrão comportamental Strategy** em **Java**, no contexto de **relatórios financeiros**.  
O objetivo é mostrar como **definir uma família de algoritmos**, **encapsulá-los em classes separadas** e torná-los **intercambiáveis em tempo de execução**, promovendo **flexibilidade e extensibilidade** no sistema.

> 💡 Ideal para situações em que o comportamento de um objeto precisa variar conforme o contexto — sem usar condicionais complexas.

---

## 🧠 Visão Geral

O **Strategy** é um **padrão comportamental** que permite que um algoritmo seja selecionado em tempo de execução.  
Em vez de utilizar `if/else` ou `switch` para decidir qual lógica executar, o comportamento é **encapsulado em classes independentes**, seguindo uma **interface comum**.

> ✨ Assim, o contexto (por exemplo, um gerador de relatórios financeiros) pode **alternar dinamicamente** entre diferentes estratégias, como gerar um relatório simplificado, detalhado ou consolidado.

---

## 🧩 Componentes do Strategy

### 🔹 **Strategy (Estratégia)**
Interface comum para todos os algoritmos suportados.  
Define o contrato que todas as estratégias concretas devem implementar.

### 🔹 **ConcreteStrategy (Estratégias Concretas)**
Implementações específicas dos diferentes algoritmos.  
Por exemplo:
- `RelatorioSimplesStrategy` → gera um relatório básico.  
- `RelatorioDetalhadoStrategy` → gera um relatório com informações completas.  
- `RelatorioConsolidadoStrategy` → compila múltiplos relatórios em um só.

### 🔹 **Context (Contexto)**
Classe que utiliza uma instância de `Strategy` para executar o comportamento.  
Permite trocar a estratégia **em tempo de execução**, sem alterar o código interno do contexto.
