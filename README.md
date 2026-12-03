# Complexidade de Algoritmos — Estruturas de Dados 2 (Unipê)

Trabalho educativo em vídeo desenvolvido para a disciplina de **Estruturas de Dados 2** do **Unipê — Centro Universitário de João Pessoa**, ministrada pelo **Prof. Edkallenn (Ed)**.

- **Tema Escolhido:** Tema 3 — Complexidade de Algoritmos *(notação Big-O, melhor/médio/pior caso e análise assintótica na prática)*
- **Integrantes da Dupla:**
  - **Luiz Gabriel**
  - **Matheus Pereira**
- **Link do Vídeo (YouTube):** [Assistir ao vídeo no YouTube](https://www.youtube.com/watch?v=xrJ5FFyZ678)

---

## Sobre o Projeto

Este repositório contém o código-fonte em Java demonstrado no vídeo, projetado para comprovar na prática como o número de operações e o tempo de execução de diferentes algoritmos crescem à medida que o tamanho da entrada (`n`) aumenta.

### Complexidades Demonstradas

| Complexidade | Nome | Algoritmo no Código | Analogia do Dia a Dia |
| --- | --- | --- | --- |
| `O(1)` | Constante | `acessoDireto` | Pegar um livro sabendo exatamente o número da prateleira |
| `O(log n)` | Logarítmica | `buscaBinaria` *(vetor ordenado)* | Procurar uma palavra no dicionário abrindo sempre ao meio |
| `O(n)` | Linear | `buscaLinear` | Procurar uma pessoa em uma fila olhando uma por uma |
| `O(n²)` | Quadrática | `temDuplicado` | Todos em uma sala cumprimentarem todos os outros |

### Experimentos Executados no Programa

1. **Teste 1 — Melhor, Médio e Pior Caso (Busca Linear, `n = 10.000`):**
   - Melhor caso (`O(1)`): elemento na primeira posição → `1` comparação.
   - Caso médio (`O(n)`): elemento no meio do vetor → `5.000` comparações.
   - Pior caso (`O(n)`): elemento inexistente → `10.000` comparações.
2. **Teste 2 — Batalha `O(n)` vs. `O(log n)` (`n = 1.000.000`, pior caso):**
   - Busca Linear: `1.000.000` comparações.
   - Busca Binária: apenas `20` comparações.
3. **Teste 3 — Crescimento Assintótico Real (`n = 1.000`, `10.000` e `30.000`):**
   - Comparativo em tabela mostrando a explosão de operações do algoritmo quadrático `O(n²)` frente às complexidades `O(1)`, `O(log n)` e `O(n)`.

---

## Estrutura do Repositório

```text
.
├── ComplexidadeDemo.java   # Implementação comentada dos algoritmos e testes práticos
└── README.md               # Documentação do trabalho e instruções de execução
```

---

## Como Compilar e Executar

### Pré-requisitos
- **Java Development Kit (JDK)** versão 8 ou superior instalado (`java -version` e `javac -version`).

### Passo a passo no terminal

1. Clone o repositório (ou baixe os arquivos):
   ```bash
   git clone https://github.com/SEU-USUARIO/ed2-complexidade-algoritmos.git
   cd ed2-complexidade-algoritmos
   ```

2. Compile o arquivo Java:
   ```bash
   javac ComplexidadeDemo.java
   ```

3. Execute o programa:
   ```bash
   java ComplexidadeDemo
   ```

### Exemplo de Saída Esperada

```text
=== TESTE 1: MELHOR, MEDIO E PIOR CASO (Busca Linear, n = 10.000) ===
Melhor caso (alvo = 0):       1 operacao(oes)
Caso medio  (alvo = 4.999):   5000 operacoes
Pior caso   (alvo = 10.000):  10000 operacoes

=== TESTE 2: BUSCA LINEAR O(n) vs BUSCA BINARIA O(log n) (n = 1.000.000) ===
Busca Linear  ->  1.000.000 comparacoes | 2.1500 ms
Busca Binaria ->         20 comparacoes | 0.0120 ms

=== TESTE 3: CRESCIMENTO ASSINTOTICO REAL (Pior Caso) ===
n        | O(1)   | O(log n) | O(n)       | O(n^2) ops      | Tempo O(n^2)
------------------------------------------------------------------------
1000     | 1      | 10       | 1000       | 499500          | 0.85 ms
10000    | 1      | 14       | 10000      | 49995000        | 24.40 ms
30000    | 1      | 15       | 30000      | 449985000       | 218.70 ms
```
