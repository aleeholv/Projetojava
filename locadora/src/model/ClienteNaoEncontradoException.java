package exceptions;

public class ClienteNaoEncontradoException extends Exception {

    public ClienteNaoEncontradoException(String mensagem) {
        super(mensagem);
    }

    public ClienteNaoEncontradoException(int id) {
        super("Cliente com ID " + id + " nao encontrado.");
    }
}