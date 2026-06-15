package controller;

import model.Categoria;
import java.util.ArrayList;
import java.util.List;

public class CategoriaController {

    private List<Categoria> categorias = new ArrayList<>();

    public void cadastrarCategoria(Categoria categoria) {
        categorias.add(categoria);
        System.out.println(" Categoria cadastrada: " + categoria.getNome());
    }

    public boolean alterarCategoria(int id, String novoNome, String novaDescricao) {
        for (Categoria c : categorias) {
            if (c.getId() == id) {
                c.setNome(novoNome);
                c.setDescricao(novaDescricao);
                System.out.println("✏ Categoria alterada com sucesso.");
                return true;
            }
        }
        System.out.println(" Categoria não encontrada.");
        return false;
    }

    public boolean excluirCategoria(int id) {
        return categorias.removeIf(c -> {
            if (c.getId() == id) {
                System.out.println(" Categoria removida: " + c.getNome());
                return true;
            }
            return false;
        });
    }

    public List<Categoria> listarCategorias() {
        return categorias;
    }

    public Categoria buscarCategoria(int id) {
        for (Categoria c : categorias) {
            if (c.getId() == id) return c;
        }
        return null;
    }
}
