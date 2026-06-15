package view;

import model.Filme;
import java.util.List;

public class FilmeView {

    public void exibirFilme(Filme filme) {
        if (filme == null) {
            System.out.println("Filme não encontrado.");
            return;
        }
        filme.exibirDetalhes(); // polimorfismo em ação aqui!
    }

    public void exibirTodosFilmes(List<Filme> filmes) {
        if (filmes.isEmpty()) {
            System.out.println("Nenhum filme cadastrado.");
            return;
        }
        System.out.println("\n📽️ === LISTA DE FILMES ===");
        for (Filme f : filmes) {
            f.exibirDetalhes();
            System.out.println("---------------------");
        }
    }

    public void exibirMensagem(String mensagem) {
        System.out.println(mensagem);
    }
}