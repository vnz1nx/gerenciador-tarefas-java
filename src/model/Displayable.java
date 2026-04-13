package model;

/**
 * CONCEITO: INTERFACE
 *
 * Uma interface define um CONTRATO: "quem implementar esta interface
 * GARANTE que terá estes métodos". Ela não sabe COMO vai funcionar,
 * só diz O QUE deve existir.
 *
 * Diferença de classe abstrata:
 * - Interface: contrato puro, sem estado, sem lógica (em geral)
 * - Classe abstrata: pode ter campos, construtores e lógica parcial
 *
 * Uma classe pode implementar VÁRIAS interfaces, mas herda de uma só classe.
 */
public interface Displayable {

    // Todo objeto Displayable sabe se exibir no console
    void exibir();

    // Todo objeto Displayable sabe gerar um texto resumido de si mesmo
    String resumo();
}
