package exeptions;

public class ArquivoNaoEncontradoException extends Exception {
    public ArquivoNaoEncontradoException(String mensagem) {
        super(mensagem);
    }
}