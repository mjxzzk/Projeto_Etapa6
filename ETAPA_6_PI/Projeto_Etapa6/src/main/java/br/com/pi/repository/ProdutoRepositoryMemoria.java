package br.com.pi.repository;

import br.com.pi.model.Produto;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class ProdutoRepositoryMemoria implements ProdutoRepository {
    private final List<Produto> produtos = new ArrayList<>();
    private int proximoId = 1;

    @Override
    public Produto salvar(Produto produto) {
        if (produto.getId() == null) {
            produto.setId(proximoId++);
            produtos.add(produto);
        } else {
            excluir(produto.getId());
            produtos.add(produto);
        }
        return produto;
    }

    @Override
    public Optional<Produto> buscarPorId(Integer id) {
        return produtos.stream().filter(p -> p.getId().equals(id)).findFirst();
    }

    @Override
    public List<Produto> listarTodos() {
        return new ArrayList<>(produtos);
    }

    @Override
    public void excluir(Integer id) {
        produtos.removeIf(p -> p.getId().equals(id));
    }
}
