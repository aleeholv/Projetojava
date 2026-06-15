package model;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class Locacao {

    private int id;

    private Cliente cliente;

    private List<ItemLocacao> itens;

    private LocalDate dataLocacao;

    private LocalDate dataDevolucao;

    public Locacao(int id, Cliente cliente) {

        this.id = id;
        this.cliente = cliente;

        this.itens = new ArrayList<>();

        this.dataLocacao = LocalDate.now();

        this.dataDevolucao = dataLocacao.plusDays(7);
    }

    public void adicionarItem(ItemLocacao item) {
        itens.add(item);
    }

    public double calcularValor() {

        double total = 0;

        for (ItemLocacao item : itens) {

            total += item.getFilme().getPrecoLocacao()
                    * item.getQuantidade();
        }

        return total;
    }

}