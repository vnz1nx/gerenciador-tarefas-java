package model;

/**
 * CONCEITO: CLASSE E OBJETO + ENCAPSULAMENTO
 *
 * Category é uma classe simples que modela uma categoria do mundo real.
 * Encapsulamento = esconder os campos (private) e controlar o acesso
 * via métodos públicos (getters/setters).
 *
 * Por que encapsular?
 * - Você decide quem pode ler e quem pode alterar cada campo
 * - Facilita validação: um setter pode checar se o valor é válido antes de aceitar
 * - Protege o estado interno do objeto de mudanças não autorizadas
 */
public class Category {

    // ENCAPSULAMENTO: campos private — ninguém acessa diretamente de fora
    private String nome;
    private String cor;

    // CONSTRUTOR: define como um objeto Category é criado
    // Todo objeto precisa ser inicializado em estado válido
    public Category(String nome, String cor) {
        this.nome = nome;
        this.cor = cor;
    }

    // GETTERS: porta de leitura controlada
    public String getNome() {
        return nome;
    }

    public String getCor() {
        return cor;
    }

    // SETTER com validação — exemplo de por que encapsular vale a pena
    public void setNome(String nome) {
        if (nome != null && !nome.trim().isEmpty()) {
            this.nome = nome;
        }
    }

    // toString(): método herdado de Object, sobrescrito para exibição útil
    @Override
    public String toString() {
        return "[" + nome + "]";
    }
}
