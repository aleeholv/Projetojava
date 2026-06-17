package interfaces;  // era: package interfaces;

public interface Autenticavel {
    boolean realizarLogin(String usuario, String senha);
    void realizarLogout();
}