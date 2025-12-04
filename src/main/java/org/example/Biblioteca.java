package org.example;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

public class Biblioteca implements Iterable<Livro>{

    private List<Livro> livros = new ArrayList<>();

    public void adicionarLivro(Livro livro) {
        this.livros.add(livro);
    }

    @Override
    public Iterator<Livro> iterator() {
        return livros.iterator();
    }
}
