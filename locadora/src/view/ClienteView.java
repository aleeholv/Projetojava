package view;

import controller.ClienteController;
import exceptions.ClienteNaoEncontradoException;
import model.Cliente;
import java.util.ArrayList;
import java.util.Scanner;

public class ClienteView {

    private ClienteController controller;
    private Scanner scanner;

    public ClienteView(ClienteController controller, Scanner scanner) {
        this.controller = controller;
        this.scanner    = scanner;
    }

    public void exibirMenu() {
        int opcao = -1;
        do {
            System.out.println("\n=============================");
            System.out.println("       MENU - CLIENTES       ");
            System.out.println("=============================");
            System.out.println("1 - Cadastrar cliente");
            System.out.println("2 - Alterar cliente");
            System.out.println("3 - Excluir cliente");
            System.out.println("4 - Listar clientes");
            System.out.println("5 - Buscar por ID");
            System.out.println("6 - Buscar por nome");
            System.out.println("7 - Buscar por CPF");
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
                case 7 -> buscarPorCpf();
                case 0 -> System.out.println("Voltando...");
                default -> System.out.println("Opcao invalida.");
            }
        } while (opcao != 0);
    }

    private void cadastrar() {
        System.out.println("\n--- Cadastrar Cliente ---");
        System.out.print("Nome: ");          String nome   = scanner.nextLine();
        System.out.print("CPF: ");           String cpf    = scanner.nextLine();
        System.out.print("Telefone: ");      String tel    = scanner.nextLine();
        System.out.print("Email: ");         String email  = scanner.nextLine();
        System.out.print("Data cadastro: "); String data   = scanner.nextLine();
        System.out.println("-- Endereco --");
        System.out.print("Rua: ");           String rua    = scanner.nextLine();
        System.out.print("Numero: ");        String num    = scanner.nextLine();
        System.out.print("Bairro: ");        String bairro = scanner.nextLine();
        System.out.print("Cidade: ");        String cidade = scanner.nextLine();
        System.out.print("Estado: ");        String estado = scanner.nextLine();
        System.out.print("CEP: ");           String cep    = scanner.nextLine();

        controller.cadastrarCliente(nome, cpf, tel, email, data, rua, num, bairro, cidade, estado, cep);
    }

    private void alterar() {
        System.out.println("\n--- Alterar Cliente ---");
        System.out.print("ID: ");            int id    = Integer.parseInt(scanner.nextLine());
        System.out.print("Novo nome: ");     String nome  = scanner.nextLine();
        System.out.print("Novo telefone: "); String tel   = scanner.nextLine();
        System.out.print("Novo email: ");    String email = scanner.nextLine();
        try {
            controller.alterarCliente(id, nome, tel, email);
        } catch (ClienteNaoEncontradoException e) {
            System.out.println("Erro: " + e.getMessage());
        }
    }

    private void excluir() {
        System.out.println("\n--- Excluir Cliente ---");
        System.out.print("ID: "); int id = Integer.parseInt(scanner.nextLine());
        try {
            controller.excluirCliente(id);
        } catch (ClienteNaoEncontradoException e) {
            System.out.println("Erro: " + e.getMessage());
        }
    }

    private void listar() {
        System.out.println("\n--- Lista de Clientes ---");
        ArrayList<Cliente> lista = controller.listarClientes();
        if (lista.isEmpty()) System.out.println("Nenhum cliente cadastrado.");
        else for (Cliente c : lista) System.out.println(c);
    }

    private void buscarPorId() {
        System.out.print("ID: "); int id = Integer.parseInt(scanner.nextLine());
        try { System.out.println(controller.buscarClientePorId(id)); }
        catch (ClienteNaoEncontradoException e) { System.out.println("Erro: " + e.getMessage()); }
    }

    private void buscarPorNome() {
        System.out.print("Nome: "); String nome = scanner.nextLine();
        ArrayList<Cliente> lista = controller.buscarClientePorNome(nome);
        if (lista.isEmpty()) System.out.println("Nenhum cliente encontrado.");
        else for (Cliente c : lista) System.out.println(c);
    }

    private void buscarPorCpf() {
        System.out.print("CPF: "); String cpf = scanner.nextLine();
        try { System.out.println(controller.buscarClientePorCpf(cpf)); }
        catch (ClienteNaoEncontradoException e) { System.out.println("Erro: " + e.getMessage()); }
    }
}