package model;

public class FilmeFisico extends Filme {

    private String tipoMidia;
    private String localizacao;
    // 1. ADICIONAMOS O ATRIBUTO DE PREÇO AQUI:
    private double precoLocacao;

    // 2. ADICIONAMOS O PREÇO NO CONSTRUTOR TAMBÉM:
    public FilmeFisico(int id, String nome, int anoLancamento, String diretor,
                       String tipoMidia, String localizacao, double precoLocacao) {
        super(id, nome, anoLancamento, diretor);
        this.tipoMidia = tipoMidia;
        this.localizacao = localizacao;
        this.precoLocacao = precoLocacao; // Inicializa o preço
    }

    @Override
    public void exibirDetalhes() {
        System.out.println("=== FILME FÍSICO ===");
        System.out.println(this);
        System.out.println("Mídia: " + tipoMidia + " | Local: " + localizacao);
        System.out.println("Preço de Locação: R$ " + precoLocacao);
    }

    @Override
    public double getPrecoLocacao() {
        return this.precoLocacao;
    }

    public void setPrecoLocacao(double precoLocacao) { this.precoLocacao = precoLocacao; }

    public String getTipoMidia() { return tipoMidia; }
    public void setTipoMidia(String tipoMidia) { this.tipoMidia = tipoMidia; }

    public String getLocalizacao() { return localizacao; }
    public void setLocalizacao(String localizacao) { this.localizacao = localizacao; }
}