package model;

import java.time.LocalDate;

/**
 * CONCEITO: ABSTRAÇÃO + CLASSE ABSTRATA
 *
 * Task é uma classe ABSTRATA. Ela representa o conceito genérico de "tarefa",
 * mas não existe no mundo real um objeto que seja "apenas uma tarefa" —
 * toda tarefa é, na prática, uma tarefa simples ou recorrente.
 *
 * Quando usar classe abstrata?
 * - Quando há lógica e campos comuns entre subclasses
 * - Quando você quer forçar que certas subclasses implementem métodos específicos
 * - Quando o conceito pai é "incompleto" por si só
 *
 * CONCEITO: COMPOSIÇÃO
 * Task TEM uma Category. Isso é composição: um objeto contém outro.
 * Contraste com herança: SimpleTask É uma Task.
 * "Tem" vs "É" = composição vs herança.
 */
public abstract class Task {

    private int id;
    private String titulo;
    private String descricao;
    private boolean concluida;
    private LocalDate dataCriacao;
    private Category categoria; // <- COMPOSIÇÃO: Task usa Category

    // CONSTRUTOR DA CLASSE ABSTRATA
    // Subclasses chamarão este construtor via super(...)
    public Task(int id, String titulo, String descricao, Category categoria) {
        this.id = id;
        this.titulo = titulo;
        this.descricao = descricao;
        this.categoria = categoria;
        this.concluida = false;
        this.dataCriacao = LocalDate.now();
    }

    // MÉTODOS ABSTRATOS: obrigam as subclasses a definir seu próprio comportamento
    // São como "espaços em branco" que cada tipo de tarefa precisa preencher
    public abstract String getTipo();

    public abstract void exibirDetalhes();

    // MÉTODO CONCRETO COMPARTILHADO: lógica que serve para TODOS os tipos de tarefa
    // Subclasses herdam este método sem precisar reescrever
    public void concluir() {
        this.concluida = true;
        System.out.println("Tarefa '" + titulo + "' marcada como concluída!");
    }

    // GETTERS E SETTERS — acesso controlado aos campos privados
    public int getId() { return id; }

    public String getTitulo() { return titulo; }
    public void setTitulo(String titulo) { this.titulo = titulo; }

    public String getDescricao() { return descricao; }
    public void setDescricao(String descricao) { this.descricao = descricao; }

    public boolean isConcluida() { return concluida; }

    public LocalDate getDataCriacao() { return dataCriacao; }

    public Category getCategoria() { return categoria; }
    public void setCategoria(Category categoria) { this.categoria = categoria; }

    // toString() sobrescrito — exibição genérica de qualquer tipo de Task
    @Override
    public String toString() {
        String status = concluida ? "[X]" : "[ ]";
        return status + " #" + id + " | " + getTipo() + " | " + categoria + " | " + titulo;
    }
}
