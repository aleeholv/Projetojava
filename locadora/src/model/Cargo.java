package model;

import java.io.Serializable;

public class Cargo implements Serializable {

    private static final long serialVersionUID = 1L;
    private static int contadorId = 1;

    private int id;
    private String nome;
    private String descricao;
    private double salarioBase;

    public Cargo(String nome, String descricao, double salarioBase) {
        this.id          = contadorId++;
        this.nome        = nome;
        this.descricao   = descricao;
        this.salarioBase = salarioBase;
    }

    public int getId()             { return id; }
    public String getNome()        { return nome; }
    public String getDescricao()   { return descricao; }
    public double getSalarioBase() { return salarioBase; }

    public void setNome(String nome)           { this.nome = nome; }
    public void setDescricao(String descricao) { this.descricao = descricao; }
    public void setSalarioBase(double sal)     { this.salarioBase = sal; }

    @Override
    public String toString() {
        return "Cargo: " + nome + " | Descricao: " + descricao +
                " | Salario Base: R$" + String.format("%.2f", salarioBase);
    }
}