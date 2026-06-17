package model;

import interfaces.Pagavel;

public abstract class Pagamento implements Pagavel {

    protected double valor;

    public Pagamento(double valor) {
        this.valor = valor;
    }

}
