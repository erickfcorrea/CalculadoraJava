<p align="center"><img src="docs/readme/banner.webp" alt="Calculadora em Java: as quatro operações e o resto da divisão, direto no terminal" width="100%"></p>

<p align="center">
  <img src="https://img.shields.io/badge/Java-terminal-123a5c?style=flat-square&logo=openjdk" alt="Java no terminal">
  <img src="https://img.shields.io/badge/sem%20depend%C3%AAncias-123a5c?style=flat-square" alt="Sem dependências">
</p>

# Calculadora em Java

Calculadora de terminal, feita para estudar Java. Você digita um número, a operação e outro número, e ela mostra o resultado. No fim, pergunta se quer fazer outra conta.

## Exemplo

```
Digite o primeiro valor:
12,5
Digite a operação (+, -, *, /):
*
Digite o segundo valor:
4
Reseultado:50.0
Deseja realizar uma nova operação ? (S/N):
N
```

## Operações

| Símbolo | Conta | Exemplo |
| :---: | --- | --- |
| `+` | Soma | `7 + 2 = 9` |
| `-` | Subtração | `7 - 2 = 5` |
| `*` | Multiplicação | `7 * 2 = 14` |
| `/` | Divisão | `7 / 2 = 3.5` |
| `%` | Resto da divisão (não é porcentagem) | `7 % 2 = 1` |

## Como executar

Precisa do Java (JDK) 11 ou mais novo.

```bash
cd Calculadora/src
java App.java
```

Com o sistema em português, use **vírgula** nos decimais (`12,5`). Com ponto, o programa avisa que o valor não é numérico e encerra.

## O que eu pratiquei

- Leitura do teclado com `Scanner`
- Repetição com `do/while` e escolha com `switch`
- Tratamento de erro com `try/catch`
- Separação do cálculo em um método próprio
