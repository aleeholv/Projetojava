package model;

import java.io.Serializable;

public class Configuracao implements Serializable {

    private static final long serialVersionUID = 1L;

    private String nomeDoSistema;
    private String versao;

    public Configuracao(String nomeDoSistema, String versao) {
        this.nomeDoSistema = nomeDoSistema;
        this.versao = versao;
    }

    public String getNomeDoSistema() { return nomeDoSistema; }
    public void setNomeDoSistema(String nome) { this.nomeDoSistema = nome; }

    public String getVersao() { return versao; }
    public void setVersao(String versao) { this.versao = versao; }

    @Override
    public String toString() {
        return "Sistema: " + nomeDoSistema + " | Versão: " + versao;
    }
}