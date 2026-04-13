import controller.TaskController;
import model.Category;
import model.RecurringTask;
import model.SimpleTask;
import service.TaskService;
import view.ConsoleView;

import java.time.LocalDate;
import java.util.Scanner;

/**
 * PONTO DE ENTRADA DO SISTEMA
 *
 * A classe Main é a única responsável por:
 * 1. Criar e conectar os componentes do sistema (montagem)
 * 2. Iniciar o loop principal da aplicação
 *
 * Observe como o sistema é montado: cada componente recebe seus colaboradores
 * pelo construtor (injeção de dependência). A Main é o único lugar que
 * conhece todos — o Controller não cria o Service, recebe-o pronto.
 *
 * FLUXO COMPLETO:
 * Main → ConsoleView (exibe menu) → usuário escolhe opção
 * → TaskController (coordena) → TaskService (processa)
 * → TaskController devolve resultado → ConsoleView exibe
 */
public class Main {

    public static void main(String[] args) {

        // ── Montagem do sistema ───────────────────────────────────────
        TaskService taskService = new TaskService();
        ConsoleView view        = new ConsoleView();
        Scanner scanner         = new Scanner(System.in);
        TaskController controller = new TaskController(taskService, view, scanner);

        // Dados de exemplo para explorar o sistema imediatamente
        carregarDadosExemplo(taskService);

        view.exibirMensagem("Bem-vindo ao Gerenciador de Tarefas — Projeto POO em Java!");

        // ── Loop principal ────────────────────────────────────────────
        int opcao;
        do {
            view.exibirMenu();

            try {
                opcao = Integer.parseInt(scanner.nextLine().trim());
            } catch (NumberFormatException e) {
                opcao = -1;
            }

            // Switch expression (Java 14+): conciso e sem fall-through acidental
            switch (opcao) {
                case 1 -> controller.adicionarTarefaSimples();
                case 2 -> controller.adicionarTarefaRecorrente();
                case 3 -> controller.listarTodas();
                case 4 -> controller.listarPendentes();
                case 5 -> controller.verDetalhes();
                case 6 -> controller.concluirTarefa();
                case 7 -> controller.removerTarefa();
                case 8 -> controller.listarPorCategoria();
                case 0 -> view.exibirMensagem("Até logo!");
                default -> view.exibirErro("Opção inválida. Escolha entre 0 e 8.");
            }

        } while (opcao != 0);

        scanner.close();
    }

    /**
     * Popula o sistema com dados reais para demonstração imediata.
     * Aqui você vê polimorfismo na prática: taskService.adicionarTarefa()
     * aceita SimpleTask e RecurringTask — ambas são subtipos de Task.
     */
    private static void carregarDadosExemplo(TaskService taskService) {
        Category trabalho = new Category("Trabalho", "azul");
        Category estudos  = new Category("Estudos", "verde");
        Category pessoal  = new Category("Pessoal", "amarelo");

        // SimpleTask com prazo e prioridade
        taskService.adicionarTarefa(new SimpleTask(
                1, "Revisar relatório mensal",
                "Verificar e corrigir o relatório de abril",
                trabalho, LocalDate.now().plusDays(3), 3
        ));

        // SimpleTask sem prazo (usa o segundo construtor — sobrecarga)
        taskService.adicionarTarefa(new SimpleTask(
                2, "Comprar mantimentos",
                "Leite, ovos, pão e frutas",
                pessoal
        ));

        // RecurringTask — tipo completamente diferente, mesmo serviço aceita
        taskService.adicionarTarefa(new RecurringTask(
                3, "Estudar Java",
                "Praticar POO com projetos educacionais",
                estudos, "diária"
        ));

        taskService.adicionarTarefa(new SimpleTask(
                4, "Atualizar portfólio",
                "Adicionar projetos recentes ao GitHub",
                trabalho, LocalDate.now().plusDays(7), 2
        ));
    }
}
