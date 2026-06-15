package model;

public abstract class Pagamento implements Pagavel {

    protected double valor;

    public Pagamento(double valor) {
        this.valor = valor;
    }

}
