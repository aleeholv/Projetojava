package controller;

import java.util.ArrayList;
import java.util.List;
import model.Locacao;

public class LocacaoController {

    private List<Locacao> locacoes =
            new ArrayList<>();

    public void realizarLocacao(
            Locacao locacao) {

        locacoes.add(locacao);
    }

    public List<Locacao> listar() {
        return locacoes;
    }

}