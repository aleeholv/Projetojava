package controller;

import model.Cliente;
import model.Endereco;
import exceptions.ClienteNaoEncontradoException;
import java.util.ArrayList;

public class ClienteController {

    private ArrayList<Cliente> clientes;

    public ClienteController() {
        this.clientes = new ArrayList<>();
    }

    public void cadastrarCliente(String nome, String cpf, String telefone, String email,
                                 String dataCadastro, String rua, String numero,
                                 String bairro, String cidade, String estado, String cep) {
        Endereco endereco = new Endereco(rua, numero, bairro, cidade, estado, cep);
        Cliente cliente = new Cliente(nome, cpf, telefone, email, dataCadastro, endereco);
        clientes.add(cliente);
        System.out.println("Cliente cadastrado com sucesso! ID: " + cliente.getId());
    }

    public void alterarCliente(int id, String nome, String telefone, String email)
            throws ClienteNaoEncontradoException {
        Cliente c = buscarClientePorId(id);
        c.setNome(nome);
        c.setTelefone(telefone);
        c.setEmail(email);
        System.out.println("Cliente ID " + id + " alterado com sucesso.");
    }

    public void excluirCliente(int id) throws ClienteNaoEncontradoException {
        Cliente c = buscarClientePorId(id);
        c.setAtivo(false);
        System.out.println("Cliente ID " + id + " desativado com sucesso.");
    }

    public ArrayList<Cliente> listarClientes() {
        ArrayList<Cliente> ativos = new ArrayList<>();
        for (Cliente c : clientes) {
            if (c.isAtivo()) ativos.add(c);
        }
        return ativos;
    }

    public Cliente buscarClientePorId(int id) throws ClienteNaoEncontradoException {
        for (Cliente c : clientes) {
            if (c.getId() == id) return c;
        }
        throw new ClienteNaoEncontradoException(id);
    }

    public ArrayList<Cliente> buscarClientePorNome(String nome) {
        ArrayList<Cliente> resultado = new ArrayList<>();
        for (Cliente c : clientes) {
            if (c.getNome().toLowerCase().contains(nome.toLowerCase()))
                resultado.add(c);
        }
        return resultado;
    }

    public Cliente buscarClientePorCpf(String cpf) throws ClienteNaoEncontradoException {
        for (Cliente c : clientes) {
            if (c.getCpf().equals(cpf)) return c;
        }
        throw new ClienteNaoEncontradoException("Cliente com CPF " + cpf + " nao encontrado.");
    }

    public ArrayList<Cliente> getTodosClientes() { return clientes; }

    public void setClientes(ArrayList<Cliente> clientes) { this.clientes = clientes; }
}