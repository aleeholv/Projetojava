package view;

public class PersistenciaView {

    public void exibirSucesso(String mensagem) {
        System.out.println("[✔] " + mensagem);
    }

    public void exibirErro(String mensagem) {
        System.out.println("[✘] ERRO: " + mensagem);
    }

    public void exibirConteudo(String conteudo) {
        System.out.println("--- Conteúdo ---");
        System.out.println(conteudo);
        System.out.println("----------------");
    }
}