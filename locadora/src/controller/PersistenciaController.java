package controller;

import model.PersistenciaDados;
import model.Backup;
import model.LogSistema;
import view.PersistenciaView;
import exeptions.ArquivoNaoEncontradoException;

public class PersistenciaController {

    private PersistenciaDados persistencia;
    private Backup backup;
    private LogSistema log;
    private PersistenciaView view;

    public PersistenciaController() {
        this.persistencia = new PersistenciaDados();
        this.backup       = new Backup();
        this.log          = new LogSistema();
        this.view         = new PersistenciaView();
    }

    public void salvar(String arquivo, String conteudo) {
        try {
            persistencia.salvarArquivo(arquivo, conteudo);
            log.registrar("Arquivo salvo: " + arquivo);
            view.exibirSucesso("Arquivo salvo: " + arquivo);
        } catch (ArquivoNaoEncontradoException e) {
            log.logErro(e.getMessage());
            view.exibirErro(e.getMessage());
        }
    }

    public void carregar(String arquivo) {
        try {
            String conteudo = persistencia.carregarArquivo(arquivo);
            view.exibirConteudo(conteudo);
        } catch (ArquivoNaoEncontradoException e) {
            log.logErro(e.getMessage());
            view.exibirErro(e.getMessage());
        }
    }

    public void fazerBackup() {
        try {
            backup.fazerBackup();
            log.registrar("Backup realizado com sucesso.");
            view.exibirSucesso("Backup realizado!");
        } catch (ArquivoNaoEncontradoException e) {
            log.logErro(e.getMessage());
            view.exibirErro(e.getMessage());
        }
    }
}