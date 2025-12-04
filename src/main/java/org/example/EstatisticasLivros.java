package org.example;

import java.util.Iterator;

public class EstatisticasLivros {
    public static int contarLivrosDisponiveis(Biblioteca biblioteca) {
        int qtd = 0;
        for (Livro livro : biblioteca) {
            if (livro.isDisponivel()) {
                qtd++;
            }
        }
        return qtd;
    }

    public static int contarTotalLivros(Biblioteca biblioteca) {
        int qtd = 0;

        Iterator<Livro> it = biblioteca.iterator();
        while (it.hasNext()) {
            qtd++;
            it.next();
        }

        return qtd;
    }
}
