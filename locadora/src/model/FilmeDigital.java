package model;

import interfaces.Reproduzivel;

public class FilmeDigital extends Filme implements Reproduzivel {

    private String formatoArquivo;
    private double tamanhoGB;

    public FilmeDigital(int id, String nome, int anoLancamento, String diretor,
                        String formatoArquivo, double tamanhoGB) {

        super(id, nome, anoLancamento, diretor);
        this.formatoArquivo = formatoArquivo;
        this.tamanhoGB = tamanhoGB;
    }

    @Override
    public void exibirDetalhes() {
        System.out.println("=== FILME DIGITAL ===");
        System.out.println(this);
        System.out.println("Formato: " + formatoArquivo + " | Tamanho: " + tamanhoGB + " GB");
    }


    @Override
    public void reproduzir() {
        System.out.println("▶ Reproduzindo filme digital: " + getNome());
    }

    @Override
    public void pausar() {
        System.out.println("⏸ Pausando filme digital: " + getNome());
    }


    public String getFormatoArquivo() { return formatoArquivo; }
    public void setFormatoArquivo(String formatoArquivo) { this.formatoArquivo = formatoArquivo; }

    public double getTamanhoGB() { return tamanhoGB; }
    public void setTamanhoGB(double tamanhoGB) { this.tamanhoGB = tamanhoGB; }
}