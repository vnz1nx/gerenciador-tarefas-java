package model;

import java.util.ArrayList;
import java.util.List;

/**
 * CONCEITO: COMPOSIÇÃO
 *
 * User TEM uma lista de Tasks. Isso é COMPOSIÇÃO:
 * um objeto é construído usando outros objetos como partes.
 *
 * Composição vs Herança — a regra prática:
 * - Use HERANÇA quando puder dizer "X É UM Y" (SimpleTask É UMA Task)
 * - Use COMPOSIÇÃO quando puder dizer "X TEM UM Y" (User TEM Tasks)
 *
 * User não HERDA de Task (seria absurdo dizer "usuário É uma tarefa").
 * User CONTÉM tasks — por isso composição é a escolha correta.
 *
 * Vantagem da composição: User pode ter tasks de qualquer tipo
 * (SimpleTask, RecurringTask) porque ambas são subtipos de Task.
 */
public class User {

    private int id;
    private String nome;
    private String email;
    private List<Task> tarefas; // <- COMPOSIÇÃO: User possui uma coleção de Tasks

    public User(int id, String nome, String email) {
        this.id = id;
        this.nome = nome;
        this.email = email;
        this.tarefas = new ArrayList<>(); // lista começa vazia, não nula
    }

    public void adicionarTarefa(Task tarefa) {
        tarefas.add(tarefa);
    }

    public void removerTarefa(int tarefaId) {
        tarefas.removeIf(t -> t.getId() == tarefaId);
    }

    public List<Task> getTarefas() {
        return new ArrayList<>(tarefas); // retorna cópia — protege a lista interna
    }

    public List<Task> getTarefasPendentes() {
        return tarefas.stream()
                .filter(t -> !t.isConcluida())
                .toList();
    }

    public int getId() { return id; }
    public String getNome() { return nome; }
    public void setNome(String nome) { this.nome = nome; }
    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }

    @Override
    public String toString() {
        return "Usuário: " + nome + " (" + email + ") | Tarefas: " + tarefas.size();
    }
}
