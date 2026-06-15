package model;

public class ItemLocacao {

    private Filme filme;
    private int quantidade;

    public ItemLocacao(Filme filme, int quantidade) {
        this.filme = filme;
        this.quantidade = quantidade;
    }

    public Filme getFilme() {
        return filme;
    }

    public int getQuantidade() {
        return quantidade;
    }

}