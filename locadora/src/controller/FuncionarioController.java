package controller;

import model.Cargo;
import model.Funcionario;
import model.Permissao;
import exeptions.LoginInvalidoException;
import java.util.ArrayList;

public class FuncionarioController {

    private ArrayList<Funcionario> funcionarios;
    private Funcionario funcionarioLogado;

    public FuncionarioController() {
        this.funcionarios      = new ArrayList<>();
        this.funcionarioLogado = null;
    }

    public void cadastrarFuncionario(String nome, String cpf, String telefone, String email,
                                     String usuario, String senha,
                                     String nomeCargo, String descCargo, double salario) {
        Cargo cargo = new Cargo(nomeCargo, descCargo, salario);
        Funcionario f = new Funcionario(nome, cpf, telefone, email, usuario, senha, cargo);
        funcionarios.add(f);
        System.out.println("Funcionario cadastrado com sucesso! ID: " + f.getId());
    }

    public void alterarFuncionario(int id, String nome, String telefone, String email)
            throws Exception {
        Funcionario f = buscarFuncionarioPorId(id);
        f.setNome(nome);
        f.setTelefone(telefone);
        f.setEmail(email);
        System.out.println("Funcionario ID " + id + " alterado com sucesso.");
    }

    public void excluirFuncionario(int id) throws Exception {
        Funcionario f = buscarFuncionarioPorId(id);
        funcionarios.remove(f);
        System.out.println("Funcionario ID " + id + " removido com sucesso.");
    }

    public ArrayList<Funcionario> listarFuncionarios() { return funcionarios; }

    public Funcionario buscarFuncionarioPorId(int id) throws Exception {
        for (Funcionario f : funcionarios) {
            if (f.getId() == id) return f;
        }
        throw new Exception("Funcionario com ID " + id + " nao encontrado.");
    }

    public ArrayList<Funcionario> buscarFuncionarioPorNome(String nome) {
        ArrayList<Funcionario> resultado = new ArrayList<>();
        for (Funcionario f : funcionarios) {
            if (f.getNome().toLowerCase().contains(nome.toLowerCase()))
                resultado.add(f);
        }
        return resultado;
    }

    public Funcionario buscarFuncionarioPorUsuario(String usuario) throws Exception {
        for (Funcionario f : funcionarios) {
            if (f.getUsuario().equals(usuario)) return f;
        }
        throw new Exception("Usuario '" + usuario + "' nao encontrado.");
    }

    public Funcionario realizarLogin(String usuario, String senha) throws LoginInvalidoException {
        for (Funcionario f : funcionarios) {
            if (f.getUsuario().equals(usuario)) {
                boolean ok = f.realizarLogin(usuario, senha);
                if (ok) { funcionarioLogado = f; return f; }
                else throw new LoginInvalidoException();
            }
        }
        throw new LoginInvalidoException("Usuario '" + usuario + "' nao encontrado.");
    }

    public void realizarLogout() {
        if (funcionarioLogado != null) {
            funcionarioLogado.realizarLogout();
            funcionarioLogado = null;
        } else {
            System.out.println("Nenhum funcionario logado.");
        }
    }

    public void adicionarPermissao(int id, String nome, String desc) throws Exception {
        Funcionario f = buscarFuncionarioPorId(id);
        f.adicionarPermissao(new Permissao(nome, desc));
        System.out.println("Permissao adicionada ao funcionario ID " + id);
    }

    public Funcionario getFuncionarioLogado()                        { return funcionarioLogado; }
    public ArrayList<Funcionario> getTodosFuncionarios()             { return funcionarios; }
    public void setFuncionarios(ArrayList<Funcionario> funcionarios) { this.funcionarios = funcionarios; }
}