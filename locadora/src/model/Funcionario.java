package model;

import interfaces.Autenticavel;
import java.io.Serializable;
import java.util.ArrayList;

public class Funcionario extends Pessoa implements Autenticavel, Serializable {

    private static final long serialVersionUID = 1L;
    private static int contadorId = 1;

    private int id;
    private String usuario;
    private String senha;
    private boolean logado;
    private Cargo cargo;
    private ArrayList<Permissao> permissoes;

    public Funcionario(String nome, String cpf, String telefone, String email,
                       String usuario, String senha, Cargo cargo) {
        super(nome, cpf, telefone, email);
        this.id         = contadorId++;
        this.usuario    = usuario;
        this.senha      = senha;
        this.logado     = false;
        this.cargo      = cargo;
        this.permissoes = new ArrayList<>();
    }

    public int getId()                          { return id; }
    public String getUsuario()                  { return usuario; }
    public boolean isLogado()                   { return logado; }
    public Cargo getCargo()                     { return cargo; }
    public ArrayList<Permissao> getPermissoes() { return permissoes; }

    public void setUsuario(String usuario) { this.usuario = usuario; }
    public void setSenha(String senha)     { this.senha = senha; }
    public void setCargo(Cargo cargo)      { this.cargo = cargo; }

    public static void setContadorId(int valor) { contadorId = valor; }

    public void adicionarPermissao(Permissao p) { permissoes.add(p); }

    public void removerPermissao(String nomePermissao) {
        permissoes.removeIf(p -> p.getNome().equalsIgnoreCase(nomePermissao));
    }

    @Override
    public boolean realizarLogin(String usuario, String senha) {
        if (this.usuario.equals(usuario) && this.senha.equals(senha)) {
            this.logado = true;
            System.out.println("Login realizado! Bem-vindo(a), " + getNome() + ".");
            return true;
        }
        System.out.println("Usuario ou senha invalidos.");
        return false;
    }

    @Override
    public void realizarLogout() {
        this.logado = false;
        System.out.println("Logout realizado. Ate logo, " + getNome() + ".");
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("\n=== FUNCIONARIO ===");
        sb.append("\nID: ").append(id);
        sb.append("\n").append(super.toString());
        sb.append("\nUsuario: ").append(usuario);
        sb.append("\nLogado: ").append(logado ? "Sim" : "Nao");
        sb.append("\n").append(cargo != null ? cargo.toString() : "Sem cargo");
        if (!permissoes.isEmpty()) {
            sb.append("\nPermissoes:");
            for (Permissao p : permissoes) sb.append("\n  - ").append(p);
        }
        return sb.toString();
    }
}