package exeptions;

public class LoginInvalidoException extends Exception {

    public LoginInvalidoException(String mensagem) {
        super(mensagem);
    }

    public LoginInvalidoException() {
        super("Usuario ou senha invalidos. Tente novamente.");
    }
}