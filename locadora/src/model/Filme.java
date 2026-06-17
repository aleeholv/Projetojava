package model;

public abstract class Filme {

    private int id;
    private String nome;
    private int anoLancamento;
    private String diretor;

    public Filme(int id, String nome, int anoLancamento, String diretor) {
        this.id = id;
        this.nome = nome;
        this.anoLancamento = anoLancamento;
        this.diretor = diretor;
    }

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public String getNome() { return nome; }
    public void setNome(String nome) { this.nome = nome; }

    public int getAnoLancamento() { return anoLancamento; }
    public void setAnoLancamento(int anoLancamento) { this.anoLancamento = anoLancamento; }

    public String getDiretor() { return diretor; }
    public void setDiretor(String diretor) { this.diretor = diretor; }

    public abstract void exibirDetalhes();

    public abstract double getPrecoLocacao();

    @Override
    public String toString() {
        return "[" + id + "] " + nome + " (" + anoLancamento + ") - Dir: " + diretor;
    }
}