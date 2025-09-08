# Sistema Distribuído de Mural de Mensagens

Este projeto implementa um sistema distribuído de mural de mensagens com autenticação, replicação entre nós e consistência eventual. Desenvolvido para uma atividade da disciplina de Sistemas Distribuídos, o sistema simula falhas e recuperação de nós, garantindo tolerância a falhas e sincronização posterior.

---

## Instruções de Execução

### Pré-requisitos

- Java 11+
- Maven instalado
- Git

---

## Formas de Execução

### Opção 1: Executar pela Classe `Main.java` (via IDE)

```bash
# 1. Clone o repositório
git clone https://github.com/Thiago-Sampaio-Santos/MuralDistribuido.git
cd mural-distribuido

# 2. Compile o projeto
mvn clean install

# 3. Execute a classe Main.java
# Isso inicializa os nós, o reconciliador e simula todo o fluxo automaticamente
```

### Opção 2: Executar os Nós Manualmente (via terminal)

```bash
# 1. Clone o repositório
git clone https://github.com/Thiago-Sampaio-Santos/MuralDistribuido.git
cd mural-distribuido

# 2. Compile o projeto
mvn clean install

# 3. Execute os nós em terminais separados
java -jar target/mural.jar 127.0.0.1 8080
java -jar target/mural.jar 127.0.0.2 8081
java -jar target/mural.jar 127.0.0.3 8082
```

---

## Evidências

As evidências da execução estão disponíveis na pasta docs/evidencias/, incluindo:

- Prints de autenticação, envio de mensagens e reconciliação.

- Arquivo logs.txt com os eventos registrados.

- Demonstração de mensagens públicas e privadas.

---

## Estrutura do Projeto

```plaintext
MuralDistribuido/
│
├── README.md                      # Descrição do projeto e instruções
├── pom.xml                        # Configuração do Maven
│
├── src/
│   └── main/
│       └── java/
│           └── muraldistribuido/
│               ├── App.java                       # Classe principal para iniciar o sistema
│               ├── Configuracao.java              # IPs, portas, parâmetros globais
│
│               ├── modelo/                        # Modelos de dados
│               │   ├── Mensagem.java              # Representa uma mensagem no mural
│               │   └── Usuario.java               # Representa um usuário autenticado
│
│               ├── servidor/                      # Lógica dos nós distribuídos
│               │   ├── NoDistribuido.java         # Representa um nó (servidor)
│               │   ├── Replicador.java            # Lógica de replicação eventual
│               │   └── Reconciliador.java         # Reconciliador após falhas
│
│               ├── cliente/                       # Interação do usuário
│               │   ├── Cliente.java               # Interface principal do cliente
│               │   ├── Autenticador.java          # Autenticação básica
│               │   ├── EnviadorMensagem.java      # Envia mensagens ao mural
│               │   └── LeitorMural.java           # Lê mensagens do mural
│
│               ├── util/                          # Funções auxiliares
│               │   ├── Log.java                   # Registro de eventos
│               │   └── Criptografia.java          # Hash de senha, validações
│
│               └── simulador/                     # Simulação de falhas
│                   └── SimuladorFalhas.java       # Derruba nós, testa reconciliação
│
└── docs/
    ├── arquitetura.png             # Diagrama da arquitetura distribuída
    ├── relatorio.pdf               # Relatório técnico do projeto
    └── evidencias/                 # Evidências de execução
        ├── envio_mensagem.png      # Print do envio de mensagem
        ├── reconciliacao_falha.png # Print da reconciliação após falha
        ├── autenticacao_ok.png     # Print da autenticação funcionando
        └── logs.txt                # Logs de execução (opcional)

```
---

## Discentes

- Hildemar Lemos de Santana Júnior
- Thiago Sampaio Santos

---
