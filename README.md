# Gerenciador de Tarefas em Java (MVC)

Sistema de gerenciamento de tarefas em **Java** estruturado em arquitetura **MVC**, com suporte a usuários, categorias, tarefas simples e tarefas recorrentes via interface de console.

## Arquitetura & Pacotes
```text
src/
├── Main.java                 # Ponto de entrada da aplicação
├── controller/
│   └── TaskController.java   # Controle de fluxo e ações do usuário
├── model/
│   ├── Task.java             # Classe base de tarefas (POO)
│   ├── SimpleTask.java       # Tarefa simples
│   ├── RecurringTask.java    # Tarefa recorrente
│   ├── Category.java         # Categorização de tarefas
│   ├── User.java             # Modelo de usuário
│   └── Displayable.java      # Interface de exibição
├── service/
│   └── TaskService.java      # Regras de negócio
├── util/
│   └── Validator.java        # Validação de entradas
└── view/
    └── ConsoleView.java      # Interação via console
```

## Como executar
```bash
javac -d out $(find src -name "*.java")
java -cp out Main
```
