package br.com.pi.repository;

import br.com.pi.model.Produto;
import java.util.List;
import java.util.Optional;

public interface ProdutoRepository {
    Produto salvar(Produto produto);
    Optional<Produto> buscarPorId(Integer id);
    List<Produto> listarTodos();
    void excluir(Integer id);
}
