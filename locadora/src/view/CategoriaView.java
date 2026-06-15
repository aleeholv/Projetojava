package view;

import model.Categoria;
import java.util.List;

public class CategoriaView {

    public void exibirCategoria(Categoria categoria) {
        if (categoria == null) {
            System.out.println("Categoria não encontrada.");
            return;
        }
        System.out.println(categoria);
    }

    public void exibirTodasCategorias(List<Categoria> categorias) {
        if (categorias.isEmpty()) {
            System.out.println("Nenhuma categoria cadastrada.");
            return;
        }
        System.out.println("\n🏷️ === LISTA DE CATEGORIAS ===");
        for (Categoria c : categorias) {
            System.out.println(c);
        }
    }

    public void exibirMensagem(String mensagem) {
        System.out.println(mensagem);
    }
}
