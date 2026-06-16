package model;

import java.io.Serializable;

public class Cliente extends Pessoa implements Serializable {

    private static final long serialVersionUID = 1L;
    private static int contadorId = 1;

    private int id;
    private String dataCadastro;
    private boolean ativo;
    private Endereco endereco;

    public Cliente(String nome, String cpf, String telefone, String email,
                   String dataCadastro, Endereco endereco) {
        super(nome, cpf, telefone, email);
        this.id           = contadorId++;
        this.dataCadastro = dataCadastro;
        this.ativo        = true;
        this.endereco     = endereco;
    }

    public int getId()              { return id; }
    public String getDataCadastro() { return dataCadastro; }
    public boolean isAtivo()        { return ativo; }
    public Endereco getEndereco()   { return endereco; }

    public void setAtivo(boolean ativo)        { this.ativo = ativo; }
    public void setEndereco(Endereco endereco) { this.endereco = endereco; }
    public void setDataCadastro(String data)   { this.dataCadastro = data; }

    public static void setContadorId(int valor) { contadorId = valor; }

    @Override
    public String toString() {
        return "\n=== CLIENTE ===" +
                "\nID: " + id +
                "\n" + super.toString() +
                "\nCadastro: " + dataCadastro +
                "\nAtivo: " + (ativo ? "Sim" : "Nao") +
                "\nEndereco: " + (endereco != null ? endereco.toString() : "Nao informado");
    }
}