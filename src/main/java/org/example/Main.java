package org.example;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        //TIP Press <shortcut actionId="ShowIntentionActions"/> with your caret at the highlighted text
        // to see how IntelliJ IDEA suggests fixing it.
        Biblioteca biblioteca = new Biblioteca();
        biblioteca.adicionarLivro(new Livro("O Senhor dos Anéis", true));
        biblioteca.adicionarLivro(new Livro("1984", false));
        biblioteca.adicionarLivro(new Livro("O Hobbit", true));

        System.out.println("Livros disponíveis: " +
                EstatisticasLivros.contarLivrosDisponiveis(biblioteca));

        System.out.println("Total de livros: " +
                EstatisticasLivros.contarTotalLivros(biblioteca));
    }
}