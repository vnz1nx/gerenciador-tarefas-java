package service;

import model.Task;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

/**
 * CAMADA SERVICE — Lógica de negócio
 *
 * O service é o "cérebro" da aplicação. Ele:
 * - Sabe como manipular os dados (adicionar, remover, buscar, filtrar)
 * - NÃO sabe como exibir nada (isso é da View)
 * - NÃO sabe quem pediu (isso é do Controller)
 *
 * CONCEITO: ENCAPSULAMENTO NO NÍVEL DE CAMADA
 * A lista `tarefas` é private. Ninguém de fora a manipula diretamente —
 * toda operação passa pelos métodos públicos deste serviço.
 *
 * CONCEITO: POLIMORFISMO EM USO
 * Este serviço trabalha com `Task` (tipo pai). Ele não precisa saber se
 * é SimpleTask ou RecurringTask — trata todas da mesma forma.
 * Isso é polimorfismo de tempo de execução (runtime polymorphism).
 */
public class TaskService {

    private final List<Task> tarefas;
    private int proximoId;

    public TaskService() {
        this.tarefas = new ArrayList<>();
        this.proximoId = 1;
    }

    public Task adicionarTarefa(Task tarefa) {
        tarefas.add(tarefa);
        proximoId++;
        return tarefa;
    }

    public boolean concluirTarefa(int id) {
        // Optional: forma elegante de lidar com "pode não existir"
        // Evita NullPointerException sem if/else aninhados
        return buscarPorId(id)
                .map(tarefa -> { tarefa.concluir(); return true; })
                .orElse(false);
    }

    public boolean removerTarefa(int id) {
        return tarefas.removeIf(t -> t.getId() == id);
    }

    public Optional<Task> buscarPorId(int id) {
        return tarefas.stream()
                .filter(t -> t.getId() == id)
                .findFirst();
    }

    public List<Task> listarTodas() {
        return new ArrayList<>(tarefas); // retorna cópia defensiva
    }

    public List<Task> listarPendentes() {
        return tarefas.stream()
                .filter(t -> !t.isConcluida())
                .toList();
    }

    public List<Task> listarPorCategoria(String nomeCategoria) {
        return tarefas.stream()
                .filter(t -> t.getCategoria().getNome().equalsIgnoreCase(nomeCategoria))
                .toList();
    }

    public int getProximoId() {
        return proximoId;
    }

    public int contarTarefas() {
        return tarefas.size();
    }
}
