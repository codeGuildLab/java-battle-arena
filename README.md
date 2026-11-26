# ⚔️ Battle Arena Engine (Java Core)

Bem-vindo ao primeiro desafio prático da nossa organização! O objetivo deste projeto é construir o motor lógico (backend via terminal) de uma **Arena de Batalhas por Turnos**, praticando os fundamentos da linguagem Java e Programação Orientada a Objetos (POO).

---

## 🎯 Objetivos de Aprendizado

Ao concluir este projeto, você terá praticado na prática:
- Criação de classes, atributos, construtores e métodos;
- Encapsulamento (`private`, `public`, *getters* e *setters* com validação);
- Herança, Classes Abstratas e Polimorfismo;
- Uso de `Enums` para representar estados e tipos fixos;
- Manipulação de listas com `ArrayList` e `Collections`;
- Tratamento de exceções customizadas (`try-catch`, `throw`);
- Entrada e saída de dados via console (`Scanner`).

---

## 🛠️ Requisitos Técnicos

- **Linguagem:** Java 17 ou superior
- **Dependências:** Apenas Java padrão (JDK) — sem uso de frameworks externos nesta fase.
- **Interface:** Linha de comando (CLI / Terminal).

---

## 📋 Escopo e Entregas (Sprints)

O desenvolvimento está dividido em 4 etapas progressivas. Abra uma *branch* e um **Pull Request** para cada etapa concluída.

### 🟢 Sprint 1: Modelagem das Criaturas e Atributos
Crie a estrutura base dos combatentes da arena.

**Requisitos:**
- Criar um `Enum` chamado `ElementType` com os valores: `FIRE`, `WATER`, `GRASS`, `NEUTRAL`.
- Criar a classe `Creature` com os atributos:
  - `name` (String)
  - `element` (ElementType)
  - `level` (int - mínimo 1, máximo 100)
  - `maxHp` (int)
  - `currentHp` (int)
  - `attack` (int)
  - `defense` (int)
  - `speed` (int)
  - `favorite` (boolean - começa como `false`)
- **Regras de negócio:**
  - O `currentHp` nunca pode ser menor que `0` nem maior que `maxHp`.
  - Criar um método `isAlive()` que retorna `true` se `currentHp > 0`.
  - Criar um método `takeDamage(int amount)` que reduz o HP atual respeitando o limite mínimo de zero.

---

### 🟡 Sprint 2: Sistema de Combate e Vantagem Elemental
Implemente a lógica de ataque e cálculo de dano entre duas criaturas.

**Requisitos:**
- Criar uma classe `BattleCalculator` responsável por calcular o dano de um ataque.
- **Fórmula base sugerida:** `Dano = (Atacante.attack - Defensor.defense / 2) * MultiplicadorElemental` (garanta que o dano mínimo seja sempre `1`).
- **Tabela de Multiplicadores Elementais:**
  - `FIRE` causa **2.0x** de dano em `GRASS` e **0.5x** em `WATER`.
  - `WATER` causa **2.0x** de dano em `FIRE` e **0.5x** em `GRASS`.
  - `GRASS` causa **2.0x** de dano em `WATER` e **0.5x** em `FIRE`.
  - Qualquer outra combinação causa **1.0x** (dano normal).
- Criar a classe `BattleEngine` que recebe duas criaturas, verifica qual tem o maior atributo `speed` para atacar primeiro e executa turnos alternados até que uma delas chegue a `0` de HP, exibindo o log de cada turno no console.

---

### 🟠 Sprint 3: Inventário do Treinador e Exceções
Crie a gestão de equipe e armazenamento (Depósito) do jogador.

**Requisitos:**
- Criar a classe `Trainer` contendo:
  - `name` (String)
  - `gold` (double - saldo inicial de `100.0`)
  - `activeTeam` (`List<Creature>` - máximo de **3** criaturas)
  - `depot` (`List<Creature>` - armazenamento ilimitado)
- **Operações obrigatórias:**
  - `captureCreature(Creature c)`: se o `activeTeam` tiver menos de 3 criaturas, adiciona na equipe; caso contrário, envia automaticamente para o `depot`.
  - `swapCreature(int teamIndex, int depotIndex)`: troca uma criatura da equipe ativa por uma do depósito.
  - `sellCreature(Creature c)`: remove a criatura do `depot` e adiciona um valor em `gold` baseado no nível dela (ex: `level * 15.0`).
- **Tratamento de Erros:**
  - Criar uma exceção customizada `InvalidActionException` e lançá-la caso o jogador tente:
    - Vender uma criatura marcada como `favorite = true`;
    - Vender a última criatura restante na equipe ativa;
    - Passar um índice inválido na troca entre equipe e depósito.

---

### 🔴 Sprint 4: Menu Interativo no Terminal
Junte todas as peças em uma aplicação executável na classe `Main`.

**Requisitos:**
- Criar um menu em loop (`while`) usando `Scanner` com as seguintes opções:
  1. Ver Equipe Ativa e Depósito (exibindo HP, Nível, Elemento e status de Favorito)
  2. Capturar nova criatura (gerada aleatoriamente de uma lista pré-cadastrada)
  3. Marcar/Desmarcar criatura como Favorita
  4. Trocar criatura entre Equipe e Depósito
  5. Vender criatura do Depósito
  6. Iniciar Batalha na Arena (contra um oponente gerado aleatoriamente)
  0. Sair

---

## 🚀 Desafio Bônus (Opcional)

Se concluir todas as sprints e quiser ir além:
- **Sistema de Evolução/Nível:** Ao vencer uma batalha, a criatura vencedora ganha experiência e sobe de nível (`levelUp()`), aumentando seus atributos base.
- **Persistência em Arquivo:** Salvar e carregar o estado do treinador (ouro e criaturas) em um arquivo `.txt` ou `.csv` utilizando `java.nio.file.Files`.

---

## 🤝 Fluxo de Trabalho no Git

1. Crie uma *branch* a partir da `main` para cada sprint (ex: `feat/sprint-1-criaturas`).
2. Faça *commits* pequenos e descritivos seguindo o padrão **Conventional Commits** com um dos 4 prefixos abaixo:
   - `feat:` para novas funcionalidades (ex: `feat: add elemental damage calculation`)
   - `fix:` para correção de bugs (ex: `fix: prevent negative HP when taking damage`)
   - `refactor:` para melhorias na estrutura do código sem alterar o comportamento (ex: `refactor: extract damage formula to BattleCalculator`)
   - `docs:` para alterações na documentação (ex: `docs: update sprint 2 rules`)
3. Ao finalizar a sprint, abra um **Pull Request** para revisão de código antes de fazer o *merge*.
