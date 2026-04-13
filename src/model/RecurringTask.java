package model;

/**
 * CONCEITO: HERANÇA + POLIMORFISMO (segunda subclasse)
 *
 * RecurringTask também estende Task, mas representa um tipo completamente
 * diferente de tarefa — com frequência e contador de execuções.
 *
 * Este é o poder do polimorfismo: código que trabalha com Task pode
 * tratar SimpleTask e RecurringTask da mesma forma, mesmo que internamente
 * sejam objetos com comportamentos distintos.
 *
 * Exemplo:
 *   List<Task> tarefas = new ArrayList<>();
 *   tarefas.add(new SimpleTask(...));
 *   tarefas.add(new RecurringTask(...));
 *   for (Task t : tarefas) {
 *       t.exibirDetalhes(); // cada um exibe do seu jeito — polimorfismo!
 *   }
 */
public class RecurringTask extends Task implements Displayable {

    private String frequencia; // "diária", "semanal", "mensal"
    private int vezesRepetida;

    public RecurringTask(int id, String titulo, String descricao,
                         Category categoria, String frequencia) {
        super(id, titulo, descricao, categoria);
        this.frequencia = frequencia;
        this.vezesRepetida = 0;
    }

    // Comportamento EXCLUSIVO desta subclasse — não existe em SimpleTask
    public void registrarExecucao() {
        vezesRepetida++;
        System.out.println("Tarefa '" + getTitulo() + "' executada! Total: " + vezesRepetida + "x");
    }

    @Override
    public String getTipo() {
        return "Recorrente";
    }

    // SOBRESCRITA: exibição completamente diferente da SimpleTask
    @Override
    public void exibirDetalhes() {
        System.out.println("  Tipo       : Tarefa Recorrente");
        System.out.println("  Título     : " + getTitulo());
        System.out.println("  Descrição  : " + getDescricao());
        System.out.println("  Categoria  : " + getCategoria());
        System.out.println("  Frequência : " + frequencia);
        System.out.println("  Repetições : " + vezesRepetida + "x realizadas");
        System.out.println("  Criada em  : " + getDataCriacao());
        System.out.println("  Status     : " + (isConcluida() ? "Encerrada" : "Ativa"));
    }

    @Override
    public void exibir() {
        System.out.println(toString());
    }

    @Override
    public String resumo() {
        return getTitulo() + " (" + frequencia + " | " + vezesRepetida + "x executada)";
    }

    public String getFrequencia() { return frequencia; }
    public int getVezesRepetida() { return vezesRepetida; }
}
