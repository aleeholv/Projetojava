package model;

public class Pix extends Pagamento {

    public Pix(double valor) {
        super(valor);
    }

    @Override
    public void processarPagamento() {

        System.out.println("PIX realizado. Valor: R$ " + valor);
    }

}