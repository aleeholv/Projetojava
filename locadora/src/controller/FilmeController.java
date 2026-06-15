
package controller;

import model.Filme;
import java.util.ArrayList;
import java.util.List;

public class FilmeController {


    private List<Filme> filmes = new ArrayList<>();

    public void cadastrarFilme(Filme filme) {
        filmes.add(filme);
        System.out.println(" Filme cadastrado: " + filme.getNome());
    }


    public boolean alterarFilme(int id, String novoNome, int novoAno, String novoDiretor) {
        for (Filme f : filmes) {
            if (f.getId() == id) {
                f.setNome(novoNome);
                f.setAnoLancamento(novoAno);
                f.setDiretor(novoDiretor);
                System.out.println(" Filme alterado com sucesso.");
                return true;
            }
        }
        System.out.println(" Filme não encontrado.");
        return false;
    }


    public boolean excluirFilme(int id) {
        return filmes.removeIf(f -> {
            if (f.getId() == id) {
                System.out.println(" Filme removido: " + f.getNome());
                return true;
            }
            return false;
        });
    }


    public List<Filme> listarFilmes() {
        return filmes;
    }


    public Filme buscarFilme(String nome) {
        for (Filme f : filmes) {
            if (f.getNome().equalsIgnoreCase(nome)) {
                return f;
            }
        }
        return null;
    }

    public Filme buscarFilme(int id) {
        for (Filme f : filmes) {
            if (f.getId() == id) {
                return f;
            }
        }
        return null;
    }
}