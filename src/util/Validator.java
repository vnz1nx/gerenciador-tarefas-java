package util;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;

/**
 * CONCEITO: CLASSE UTILITÁRIA
 *
 * Validator contém métodos estáticos de apoio — funções puras que não
 * precisam de estado (sem campos de instância). Por isso:
 * - Todos os métodos são static (chamados direto na classe, sem new)
 * - O construtor é private (impede criar instâncias inúteis)
 *
 * Essa é uma aplicação do princípio SRP (Single Responsibility Principle):
 * Validator só valida — não sabe de tarefas, usuários ou tela.
 */
public class Validator {

    private static final DateTimeFormatter FORMATO_DATA =
            DateTimeFormatter.ofPattern("dd/MM/yyyy");

    // Construtor privado: sinaliza que esta classe não deve ser instanciada
    private Validator() {}

    public static boolean naoVazio(String texto) {
        return texto != null && !texto.trim().isEmpty();
    }

    // Tenta converter String em LocalDate; retorna null se o formato for inválido
    public static LocalDate parsarData(String texto) {
        if (!naoVazio(texto)) return null;
        try {
            return LocalDate.parse(texto.trim(), FORMATO_DATA);
        } catch (DateTimeParseException e) {
            return null; // entrada inválida — trata com segurança
        }
    }

    public static boolean emailValido(String email) {
        return naoVazio(email) && email.contains("@") && email.contains(".");
    }

    public static boolean intervaloValido(int valor, int min, int max) {
        return valor >= min && valor <= max;
    }
}
