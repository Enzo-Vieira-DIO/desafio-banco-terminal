# 🏦 Desafio Banco Terminal

Simulador de abertura de conta bancária via terminal/console — desafio prático do módulo **Fundamentos da Plataforma Java** da **Formação Java Developer (DIO)**.

---

## 📋 Descrição do Desafio

> **Objetivo:** Ponha em prática os fundamentos da linguagem e noções de regras de estrutura de sintaxe.
>
> Agora é a sua vez de ser o protagonista! Implemente o desafio sugerido pela expert criando um repositório próprio e, com isso, aumentando ainda mais seu portfólio de projetos no GitHub!

O programa solicita dados do usuário via terminal (`Scanner`) e exibe uma mensagem de confirmação formatada com as informações da conta criada.

---

## 🚀 Funcionalidades

- ✅ Leitura interativa de dados via `Scanner`
- ✅ Tipos de dados adequados: `String`, `int`, `double`
- ✅ Formatação de saída com `printf` (moeda com 2 casas decimais)
- ✅ Locale US para separador decimal em ponto (`.`)
- ✅ Try-with-resources para fechamento automático do `Scanner`
- ✅ Tratamento correto do buffer entre `nextInt()` e `nextLine()`

---

## 🛠️ Tecnologias

| Tecnologia | Versão |
|------------|--------|
| Java | 17+ (compatível 8+) |
| VS Code | Com Extension Pack for Java |
| Git | Para versionamento |

---

## 📁 Estrutura do Projeto

```text
desafio-banco-terminal/
├── src/
│   └── ContaTerminal.java    # Classe principal
├── .gitignore
└── README.md
```

---

## ▶️ Como Executar

### Pré-requisitos
- Java JDK 17+ instalado e configurado no PATH
- Git (opcional, para clonar)

### Passos

```bash
# 1. Clone o repositório
git clone https://github.com/Enzo-Vieira-DIO/desafio-banco-terminal.git
cd desafio-banco-terminal

# 2. Compile
javac src/ContaTerminal.java -d out

# 3. Execute
java -cp out ContaTerminal
```

### Exemplo de execução

```text
Por favor, digite o número da agência: 0001
Por favor, digite o número da conta: 12345
Por favor, digite o nome do cliente: Enzo Vieira
Por favor, digite o saldo inicial: 1500.00

Olá Enzo Vieira, obrigado por criar uma conta em nosso banco,
sua agência é 0001, conta 12345 e seu saldo 1500.00 já está disponível para saque.
```

---

## 💡 Conceitos Aplicados

| Conceito | Aplicação |
|----------|-----------|
| **Scanner** | Entrada interativa via `System.in` |
| **Locale.US** | Garante ponto (`.`) como separador decimal |
| **Tipos primitivos** | `int` (número), `double` (saldo), `String` (texto) |
| **printf / String.format** | Saída formatada (`%.2f` para moeda) |
| **try-with-resources** | Fechamento automático do `Scanner` |
| **Buffer management** | `scanner.nextLine()` após `nextInt()` |

---

## 📚 Referências

- **Curso:** [Formação Java Developer - DIO](https://web.dio.me/track/formacao-java-developer)
- **Módulo:** Fundamentos da Plataforma Java → Simulando Uma Conta Bancária Através Do Terminal/Console
- **Slides:** [Apresentação do desafio](https://docs.google.com/presentation/d/1kt8Qcrkcv0S0aph4vNcDHeo8G2ek6uyQ/edit?usp=sharing&ouid=105300330738120646134&rtpof=true&sd=true)
- **Projeto base DIO:** [trilha-java-basico/desafios/sintaxe](https://github.com/digitalinnovationone/trilha-java-basico/tree/main/desafios/sintaxe)

---

## 👨‍💻 Autor

**Enzo Vieira**  
Estudante de Análise e Desenvolvimento de Sistemas (5º semestre) — UniBF  
📍 São Paulo, Brasil

[![LinkedIn](https://img.shields.io/badge/LinkedIn-0077B5?style=for-the-badge&logo=linkedin&logoColor=white)](https://linkedin.com/in/enzovieira3012)
[![GitHub](https://img.shields.io/badge/GitHub-100000?style=for-the-badge&logo=github&logoColor=white)](https://github.com/Enzo-Vieira-DIO)
[![Email](https://img.shields.io/badge/Email-D14836?style=for-the-badge&logo=gmail&logoColor=white)](mailto:enzovieira.trabalho@outlook.com)

---

## 📄 Licença

Este projeto está sob a licença MIT. Veja o arquivo [LICENSE](LICENSE) para mais detalhes.

---

> *"O trabalho é a realização do possível."* — Maira Kalman