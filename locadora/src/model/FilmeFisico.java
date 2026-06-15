package model;

public class FilmeFisico extends Filme {

    private String tipoMidia;
    private String localizacao;

    public FilmeFisico(int id, String nome, int anoLancamento, String diretor,
                       String tipoMidia, String localizacao) {
        super(id, nome, anoLancamento, diretor);
        this.tipoMidia = tipoMidia;
        this.localizacao = localizacao;
    }

    // SOBRESCRITA do método abstrato de Filme
    @Override
    public void exibirDetalhes() {
        System.out.println("=== FILME FÍSICO ===");
        System.out.println(this);
        System.out.println("Mídia: " + tipoMidia + " | Local: " + localizacao);
    }

    public String getTipoMidia() { return tipoMidia; }
    public void setTipoMidia(String tipoMidia) { this.tipoMidia = tipoMidia; }

    public String getLocalizacao() { return localizacao; }
    public void setLocalizacao(String localizacao) { this.localizacao = localizacao; }
}