package br.com.pi.validation;

import br.com.pi.model.Produto;
import java.util.ArrayList;
import java.util.List;

public class ProdutoValidator {
    public List<String> validar(Produto produto) {
        List<String> erros = new ArrayList<>();
        if (produto == null) {
            erros.add("Produto não informado.");
            return erros;
        }
        if (produto.getNome() == null || produto.getNome().trim().isEmpty())
            erros.add("O nome do produto é obrigatório.");
        if (produto.getCategoria() == null || produto.getCategoria().trim().isEmpty())
            erros.add("A categoria é obrigatória.");
        if (produto.getUnidades() == null || produto.getUnidades() < 0)
            erros.add("As unidades devem ser informadas e não podem ser negativas.");
        return erros;
    }
}
