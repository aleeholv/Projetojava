package model;

public class Genero extends Categoria {

    private String estilo;

    public Genero(int id, String nome, String descricao, String estilo) {
        super(id, nome, descricao);
        this.estilo = estilo;
    }

    public String getEstilo() { return estilo; }
    public void setEstilo(String estilo) { this.estilo = estilo; }

    @Override
    public String toString() {
        return super.toString() + " | Estilo: " + estilo;
    }
}
