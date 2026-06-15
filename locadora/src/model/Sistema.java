package model;

import java.io.Serializable;

public class Sistema implements Serializable {

    private static final long serialVersionUID = 1L;

    private Configuracao configuracao;
    private Sessao sessaoAtual;

    public Sistema() {
        this.configuracao = new Configuracao("LocaFilmes", "1.0");
    }

    public void iniciarSessao(String usuario) {
        this.sessaoAtual = new Sessao(usuario);
        System.out.println("Sessão iniciada para: " + usuario);
    }

    public void encerrarSessao() {
        if (sessaoAtual != null) sessaoAtual.encerrar();
    }

    public Configuracao getConfiguracao() { return configuracao; }
    public Sessao getSessaoAtual() { return sessaoAtual; }
}