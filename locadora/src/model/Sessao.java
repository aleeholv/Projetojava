package model;

import java.io.Serializable;
import java.time.LocalDateTime;

public class Sessao implements Serializable {

    private static final long serialVersionUID = 1L;

    private String usuarioAtivo;
    private LocalDateTime inicio;
    private boolean ativa;

    public Sessao(String usuarioAtivo) {
        this.usuarioAtivo = usuarioAtivo;
        this.inicio = LocalDateTime.now();
        this.ativa = true;
    }

    public void encerrar() {
        this.ativa = false;
        System.out.println("Sessão encerrada para: " + usuarioAtivo);
    }

    public String getUsuarioAtivo() { return usuarioAtivo; }
    public LocalDateTime getInicio() { return inicio; }
    public boolean isAtiva() { return ativa; }
}