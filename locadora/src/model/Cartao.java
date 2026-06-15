package model;

public class Cartao extends Pagamento {

    public Cartao(double valor) {
        super(valor);
    }

    @Override
    public void processarPagamento() {

        System.out.println(
                "Cartão aprovado. Valor: R$ " + valor
        );
    }

}