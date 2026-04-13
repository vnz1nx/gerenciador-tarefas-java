package view;

import model.Task;

import java.util.List;

/**
 * CAMADA VIEW — Apresentação
 *
 * A View tem UMA única responsabilidade: exibir informações para o usuário.
 * Ela não toma decisões, não processa regras, não acessa dados diretamente.
 *
 * Por que separar a View?
 * - Se amanhã trocar console por interface gráfica, só muda esta camada
 * - Controller e Service continuam intactos
 *
 * CONCEITO: POLIMORFISMO EM exibirLista()
 * O método recebe uma List<Task>. Ao chamar t.toString() ou t.exibirDetalhes(),
 * Java automaticamente executa o método da subclasse correta (SimpleTask ou
 * RecurringTask), sem que a View precise saber qual tipo é.
 * Isso é o coração do polimorfismo de tempo de execução.
 */
public class ConsoleView {

    private static final String BORDA_GROSSA = "═".repeat(52);
    private static final String BORDA_FINA   = "─".repeat(52);

    public void exibirCabecalho(String titulo) {
        System.out.println("\n" + BORDA_GROSSA);
        System.out.println("  " + titulo);
        System.out.println(BORDA_GROSSA);
    }

    public void exibirMenu() {
        System.out.println("\n" + BORDA_FINA);
        System.out.println("  GERENCIADOR DE TAREFAS — POO em Java");
        System.out.println(BORDA_FINA);
        System.out.println("  1. Adicionar Tarefa Simples");
        System.out.println("  2. Adicionar Tarefa Recorrente");
        System.out.println("  3. Listar Todas as Tarefas");
        System.out.println("  4. Listar Tarefas Pendentes");
        System.out.println("  5. Ver Detalhes de uma Tarefa");
        System.out.println("  6. Concluir Tarefa");
        System.out.println("  7. Remover Tarefa");
        System.out.println("  8. Filtrar por Categoria");
        System.out.println("  0. Sair");
        System.out.println(BORDA_FINA);
        System.out.print("  Escolha: ");
    }

    public void exibirLista(List<Task> tarefas, String titulo) {
        exibirCabecalho(titulo);
        if (tarefas.isEmpty()) {
            System.out.println("  Nenhuma tarefa encontrada.");
            return;
        }
        // POLIMORFISMO: Task.toString() chama a versão correta de cada subclasse
        for (Task t : tarefas) {
            System.out.println("  " + t);
        }
        System.out.println(BORDA_FINA);
        System.out.println("  Total: " + tarefas.size() + " tarefa(s)");
    }

    public void exibirDetalhes(Task tarefa) {
        exibirCabecalho("DETALHES DA TAREFA");
        // POLIMORFISMO: chama exibirDetalhes() da subclasse correta em tempo de execução
        tarefa.exibirDetalhes();
    }

    public void exibirMensagem(String mensagem) {
        System.out.println("\n  >> " + mensagem);
    }

    public void exibirErro(String mensagem) {
        System.out.println("\n  [ERRO] " + mensagem);
    }
}
