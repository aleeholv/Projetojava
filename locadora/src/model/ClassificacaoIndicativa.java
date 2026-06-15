package model;

public class ClassificacaoIndicativa extends Categoria {

    private int idadeMinima;

    public ClassificacaoIndicativa(int id, String nome, String descricao, int idadeMinima) {
        super(id, nome, descricao);
        this.idadeMinima = idadeMinima;
    }

    public int getIdadeMinima() { return idadeMinima; }
    public void setIdadeMinima(int idadeMinima) { this.idadeMinima = idadeMinima; }

    @Override
    public String toString() {
        return super.toString() + " | Idade mínima: " + idadeMinima;
    }
}