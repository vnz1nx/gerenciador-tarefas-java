package controller;

import model.Category;
import model.RecurringTask;
import model.SimpleTask;
import model.Task;
import service.TaskService;
import util.Validator;
import view.ConsoleView;

import java.time.LocalDate;
import java.util.Optional;
import java.util.Scanner;

/**
 * CAMADA CONTROLLER — Coordenação
 *
 * O Controller é o intermediário: recebe a ação do usuário (via Scanner),
 * chama o serviço correto, e devolve o resultado para a View exibir.
 *
 * Ele NÃO contém lógica de negócio (isso é do Service).
 * Ele NÃO exibe nada diretamente (isso é da View).
 * Ele apenas COORDENA.
 *
 * CONCEITO: INJEÇÃO DE DEPENDÊNCIA
 * O Controller não cria seu Service ou View — recebe-os pelo construtor.
 * Isso torna o código mais flexível e testável: em testes, você pode
 * passar versões "falsas" (mocks) de Service e View.
 */
public class TaskController {

    private final TaskService taskService;
    private final ConsoleView view;
    private final Scanner scanner;

    // INJEÇÃO DE DEPENDÊNCIA: colaboradores chegam prontos pelo construtor
    public TaskController(TaskService taskService, ConsoleView view, Scanner scanner) {
        this.taskService = taskService;
        this.view = view;
        this.scanner = scanner;
    }

    public void adicionarTarefaSimples() {
        view.exibirCabecalho("NOVA TAREFA SIMPLES");

        System.out.print("  Título: ");
        String titulo = scanner.nextLine();

        if (!Validator.naoVazio(titulo)) {
            view.exibirErro("Título não pode ser vazio!");
            return;
        }

        System.out.print("  Descrição: ");
        String descricao = scanner.nextLine();

        System.out.print("  Categoria (ex: Trabalho, Estudos, Pessoal): ");
        String catNome = scanner.nextLine();
        Category categoria = new Category(catNome.trim(), "azul");

        System.out.print("  Prazo (dd/MM/yyyy, ou Enter para ignorar): ");
        String prazoStr = scanner.nextLine();
        LocalDate prazo = Validator.parsarData(prazoStr);

        System.out.print("  Prioridade (1=baixa, 2=média, 3=alta): ");
        int prioridade = lerInteiro(1);
        if (!Validator.intervaloValido(prioridade, 1, 3)) prioridade = 1;

        // POLIMORFISMO DE SOBRECARGA: escolhe qual construtor de SimpleTask chamar
        SimpleTask tarefa;
        if (prazo != null) {
            tarefa = new SimpleTask(taskService.getProximoId(), titulo, descricao, categoria, prazo, prioridade);
        } else {
            tarefa = new SimpleTask(taskService.getProximoId(), titulo, descricao, categoria);
        }

        taskService.adicionarTarefa(tarefa);
        view.exibirMensagem("Tarefa '" + titulo + "' adicionada! ID: " + tarefa.getId());
    }

    public void adicionarTarefaRecorrente() {
        view.exibirCabecalho("NOVA TAREFA RECORRENTE");

        System.out.print("  Título: ");
        String titulo = scanner.nextLine();

        if (!Validator.naoVazio(titulo)) {
            view.exibirErro("Título não pode ser vazio!");
            return;
        }

        System.out.print("  Descrição: ");
        String descricao = scanner.nextLine();

        System.out.print("  Categoria (ex: Saúde, Estudos, Rotina): ");
        String catNome = scanner.nextLine();
        Category categoria = new Category(catNome.trim(), "verde");

        System.out.print("  Frequência (diária / semanal / mensal): ");
        String frequencia = scanner.nextLine();

        RecurringTask tarefa = new RecurringTask(
                taskService.getProximoId(), titulo, descricao, categoria, frequencia
        );

        taskService.adicionarTarefa(tarefa);
        view.exibirMensagem("Tarefa recorrente '" + titulo + "' adicionada! ID: " + tarefa.getId());
    }

    public void listarTodas() {
        view.exibirLista(taskService.listarTodas(), "TODAS AS TAREFAS");
    }

    public void listarPendentes() {
        view.exibirLista(taskService.listarPendentes(), "TAREFAS PENDENTES");
    }

    public void verDetalhes() {
        System.out.print("\n  ID da tarefa: ");
        int id = lerInteiro(-1);

        Optional<Task> tarefa = taskService.buscarPorId(id);
        if (tarefa.isPresent()) {
            view.exibirDetalhes(tarefa.get());
        } else {
            view.exibirErro("Tarefa #" + id + " não encontrada.");
        }
    }

    public void concluirTarefa() {
        System.out.print("\n  ID da tarefa a concluir: ");
        int id = lerInteiro(-1);

        if (!taskService.concluirTarefa(id)) {
            view.exibirErro("Tarefa #" + id + " não encontrada.");
        }
    }

    public void removerTarefa() {
        System.out.print("\n  ID da tarefa a remover: ");
        int id = lerInteiro(-1);

        if (taskService.removerTarefa(id)) {
            view.exibirMensagem("Tarefa #" + id + " removida.");
        } else {
            view.exibirErro("Tarefa #" + id + " não encontrada.");
        }
    }

    public void listarPorCategoria() {
        System.out.print("\n  Categoria: ");
        String categoria = scanner.nextLine();
        view.exibirLista(
                taskService.listarPorCategoria(categoria),
                "CATEGORIA: " + categoria.toUpperCase()
        );
    }

    // Método auxiliar privado — lê inteiro com tratamento de entrada inválida
    private int lerInteiro(int valorPadrao) {
        try {
            return Integer.parseInt(scanner.nextLine().trim());
        } catch (NumberFormatException e) {
            return valorPadrao;
        }
    }
}
