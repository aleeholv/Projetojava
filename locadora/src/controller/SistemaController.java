package controller;

import model.Sistema;
import view.SistemaView;

public class SistemaController {

    private Sistema sistema;
    private SistemaView view;

    public SistemaController() {
        this.sistema = new Sistema();
        this.view    = new SistemaView();
    }

    public void iniciar(String usuario) {
        sistema.iniciarSessao(usuario);
        view.exibirMensagem("Sessão iniciada para: " + usuario);
        view.exibirConfiguracao(sistema.getConfiguracao().toString());
    }

    public void encerrar() {
        sistema.encerrarSessao();
        view.exibirMensagem("Sistema encerrado.");
    }
}