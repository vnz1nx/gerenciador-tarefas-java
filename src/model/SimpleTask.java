package model;

import java.time.LocalDate;

/**
 * CONCEITO: HERANÇA
 *
 * SimpleTask ESTENDE Task. Isso significa:
 * - SimpleTask herda todos os campos e métodos de Task
 * - SimpleTask adiciona seus próprios campos (prazo, prioridade)
 * - SimpleTask DEVE implementar os métodos abstratos de Task
 *
 * CONCEITO: POLIMORFISMO — SOBRESCRITA (Override)
 * SimpleTask redefine getTipo() e exibirDetalhes() com comportamento próprio.
 * O @Override avisa o compilador: "estou sobrescrevendo um método da superclasse".
 *
 * CONCEITO: POLIMORFISMO — SOBRECARGA (Overload)
 * Dois construtores com o mesmo nome mas assinaturas diferentes.
 * Java escolhe qual usar baseado nos argumentos passados.
 */
public class SimpleTask extends Task implements Displayable {

    private LocalDate prazo;
    private int prioridade; // 1=baixa, 2=média, 3=alta

    // CONSTRUTOR COMPLETO — com prazo e prioridade definidos
    public SimpleTask(int id, String titulo, String descricao, Category categoria,
                      LocalDate prazo, int prioridade) {
        super(id, titulo, descricao, categoria); // delega ao construtor de Task
        this.prazo = prazo;
        this.prioridade = prioridade;
    }

    // SOBRECARGA: mesmo construtor, sem prazo — usa valores padrão
    // Isso é polimorfismo de tempo de compilação (compile-time polymorphism)
    public SimpleTask(int id, String titulo, String descricao, Category categoria) {
        super(id, titulo, descricao, categoria);
        this.prazo = null;
        this.prioridade = 1; // padrão: baixa
    }

    // SOBRESCRITA: cada subclasse define seu próprio tipo
    @Override
    public String getTipo() {
        return "Simples";
    }

    // SOBRESCRITA: exibição específica de tarefa simples
    @Override
    public void exibirDetalhes() {
        System.out.println("  Tipo      : Tarefa Simples");
        System.out.println("  Título    : " + getTitulo());
        System.out.println("  Descrição : " + getDescricao());
        System.out.println("  Categoria : " + getCategoria());
        System.out.println("  Prazo     : " + (prazo != null ? prazo : "Sem prazo"));
        System.out.println("  Prioridade: " + getPrioridadeTexto());
        System.out.println("  Criada em : " + getDataCriacao());
        System.out.println("  Status    : " + (isConcluida() ? "Concluída" : "Pendente"));
    }

    // IMPLEMENTAÇÃO DA INTERFACE Displayable
    @Override
    public void exibir() {
        System.out.println(toString());
    }

    @Override
    public String resumo() {
        return getTitulo() + " (" + getPrioridadeTexto() + ")";
    }

    private String getPrioridadeTexto() {
        return switch (prioridade) {
            case 3 -> "ALTA";
            case 2 -> "MÉDIA";
            default -> "BAIXA";
        };
    }

    public LocalDate getPrazo() { return prazo; }
    public void setPrazo(LocalDate prazo) { this.prazo = prazo; }
    public int getPrioridade() { return prioridade; }
    public void setPrioridade(int prioridade) { this.prioridade = prioridade; }
}
