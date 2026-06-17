package view;

import controller.FuncionarioController;
import exeptions.LoginInvalidoException;
import model.Funcionario;
import java.util.ArrayList;
import java.util.Scanner;

public class FuncionarioView {

    private FuncionarioController controller;
    private Scanner scanner;

    public FuncionarioView(FuncionarioController controller, Scanner scanner) {
        this.controller = controller;
        this.scanner    = scanner;
    }

    public void exibirMenu() {
        int opcao = -1;
        do {
            System.out.println("\n=============================");
            System.out.println("     MENU - FUNCIONARIOS     ");
            System.out.println("=============================");
            System.out.println("1 - Cadastrar funcionario");
            System.out.println("2 - Alterar funcionario");
            System.out.println("3 - Excluir funcionario");
            System.out.println("4 - Listar funcionarios");
            System.out.println("5 - Buscar por ID");
            System.out.println("6 - Buscar por nome");
            System.out.println("7 - Adicionar permissao");
            System.out.println("0 - Voltar");
            System.out.print("Opcao: ");
            opcao = Integer.parseInt(scanner.nextLine());

            switch (opcao) {
                case 1 -> cadastrar();
                case 2 -> alterar();
                case 3 -> excluir();
                case 4 -> listar();
                case 5 -> buscarPorId();
                case 6 -> buscarPorNome();
                case 7 -> adicionarPermissao();
                case 0 -> System.out.println("Voltando...");
                default -> System.out.println("Opcao invalida.");
            }
        } while (opcao != 0);
    }

    private void cadastrar() {
        System.out.println("\n--- Cadastrar Funcionario ---");
        System.out.print("Nome: ");          String nome    = scanner.nextLine();
        System.out.print("CPF: ");           String cpf     = scanner.nextLine();
        System.out.print("Telefone: ");      String tel     = scanner.nextLine();
        System.out.print("Email: ");         String email   = scanner.nextLine();
        System.out.print("Usuario: ");       String usuario = scanner.nextLine();
        System.out.print("Senha: ");         String senha   = scanner.nextLine();
        System.out.println("-- Cargo --");
        System.out.print("Nome do cargo: "); String cargo   = scanner.nextLine();
        System.out.print("Descricao: ");     String desc    = scanner.nextLine();
        System.out.print("Salario base: ");  double salario = Double.parseDouble(scanner.nextLine());

        controller.cadastrarFuncionario(nome, cpf, tel, email, usuario, senha, cargo, desc, salario);
    }

    private void alterar() {
        System.out.println("\n--- Alterar Funcionario ---");
        System.out.print("ID: ");            int id    = Integer.parseInt(scanner.nextLine());
        System.out.print("Novo nome: ");     String nome  = scanner.nextLine();
        System.out.print("Novo telefone: "); String tel   = scanner.nextLine();
        System.out.print("Novo email: ");    String email = scanner.nextLine();
        try { controller.alterarFuncionario(id, nome, tel, email); }
        catch (Exception e) { System.out.println("Erro: " + e.getMessage()); }
    }

    private void excluir() {
        System.out.println("\n--- Excluir Funcionario ---");
        System.out.print("ID: "); int id = Integer.parseInt(scanner.nextLine());
        try { controller.excluirFuncionario(id); }
        catch (Exception e) { System.out.println("Erro: " + e.getMessage()); }
    }

    private void listar() {
        System.out.println("\n--- Lista de Funcionarios ---");
        ArrayList<Funcionario> lista = controller.listarFuncionarios();
        if (lista.isEmpty()) System.out.println("Nenhum funcionario cadastrado.");
        else for (Funcionario f : lista) System.out.println(f);
    }

    private void buscarPorId() {
        System.out.print("ID: "); int id = Integer.parseInt(scanner.nextLine());
        try { System.out.println(controller.buscarFuncionarioPorId(id)); }
        catch (Exception e) { System.out.println("Erro: " + e.getMessage()); }
    }

    private void buscarPorNome() {
        System.out.print("Nome: "); String nome = scanner.nextLine();
        ArrayList<Funcionario> lista = controller.buscarFuncionarioPorNome(nome);
        if (lista.isEmpty()) System.out.println("Nenhum funcionario encontrado.");
        else for (Funcionario f : lista) System.out.println(f);
    }

    private void adicionarPermissao() {
        System.out.print("ID do funcionario: "); int id      = Integer.parseInt(scanner.nextLine());
        System.out.print("Nome da permissao: ");  String nome = scanner.nextLine();
        System.out.print("Descricao: ");          String desc = scanner.nextLine();
        try { controller.adicionarPermissao(id, nome, desc); }
        catch (Exception e) { System.out.println("Erro: " + e.getMessage()); }
    }

    public boolean telaLogin() {
        System.out.println("\n=============================");
        System.out.println("           LOGIN             ");
        System.out.println("=============================");
        System.out.print("Usuario: "); String usuario = scanner.nextLine();
        System.out.print("Senha: ");   String senha   = scanner.nextLine();
        try {
            controller.realizarLogin(usuario, senha);
            return true;
        } catch (LoginInvalidoException e) {
            System.out.println("Erro: " + e.getMessage());
            return false;
        }
    }

    public void telaLogout() { controller.realizarLogout(); }
}