package model;

import interfaces.Reproduzivel;

public class FilmeDigital extends Filme implements Reproduzivel {

    private String formatoArquivo;
    private double tamanhoGB;
    // 1. ADICIONAMOS O ATRIBUTO DE PREÇO AQUI:
    private double precoLocacao;

    // 2. ADICIONAMOS O PREÇO NO CONSTRUTOR TAMBÉM:
    public FilmeDigital(int id, String nome, int anoLancamento, String diretor,
                        String formatoArquivo, double tamanhoGB, double precoLocacao) {

        super(id, nome, anoLancamento, diretor);
        this.formatoArquivo = formatoArquivo;
        this.tamanhoGB = tamanhoGB;
        this.precoLocacao = precoLocacao; // Inicializa o preço
    }

    @Override
    public void exibirDetalhes() {
        System.out.println("=== FILME DIGITAL ===");
        System.out.println(this);
        System.out.println("Formato: " + formatoArquivo + " | Tamanho: " + tamanhoGB + " GB");
        System.out.println("Preço de Locação: R$ " + precoLocacao);
    }

    @Override
    public void reproduzir() {
        System.out.println("▶ Reproduzindo filme digital: " + getNome());
    }

    @Override
    public void pausar() {
        System.out.println("⏸ Pausando filme digital: " + getNome());
    }

    @Override
    public double getPrecoLocacao() {
        return this.precoLocacao;
    }

    public void setPrecoLocacao(double precoLocacao) { this.precoLocacao = precoLocacao; }

    public String getFormatoArquivo() { return formatoArquivo; }
    public void setFormatoArquivo(String formatoArquivo) { this.formatoArquivo = formatoArquivo; }

    public double getTamanhoGB() { return tamanhoGB; }
    public void setTamanhoGB(double tamanhoGB) { this.tamanhoGB = tamanhoGB; }
}