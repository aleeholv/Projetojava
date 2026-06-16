package model;

import java.io.Serializable;

public class Permissao implements Serializable {

    private static final long serialVersionUID = 1L;

    private String nome;
    private String descricao;

    public Permissao(String nome, String descricao) {
        this.nome      = nome;
        this.descricao = descricao;
    }

    public String getNome()      { return nome; }
    public String getDescricao() { return descricao; }

    public void setNome(String nome)           { this.nome = nome; }
    public void setDescricao(String descricao) { this.descricao = descricao; }

    @Override
    public String toString() {
        return "Permissao: " + nome + " | " + descricao;
    }
}