package br.com.pi.service;

import br.com.pi.model.Produto;
import br.com.pi.repository.ProdutoRepository;
import br.com.pi.validation.ProdutoValidator;
import java.util.List;

public class ProdutoService {
    private final ProdutoRepository repository;
    private final ProdutoValidator validator;

    public ProdutoService(ProdutoRepository repository, ProdutoValidator validator) {
        this.repository = repository;
        this.validator = validator;
    }

    public Produto cadastrar(Produto produto) {
        validar(produto);
        return repository.salvar(produto);
    }

    public Produto buscar(Integer id) {
        return repository.buscarPorId(id)
                .orElseThrow(() -> new IllegalArgumentException("Produto não encontrado."));
    }

    public Produto atualizar(Integer id, Produto novosDados) {
        Produto atual = buscar(id);
        atual.setNome(novosDados.getNome());
        atual.setCategoria(novosDados.getCategoria());
        atual.setUnidades(novosDados.getUnidades());
        validar(atual);
        return repository.salvar(atual);
    }

    public List<Produto> listar() { return repository.listarTodos(); }

    public void excluir(Integer id) {
        buscar(id);
        repository.excluir(id);
    }

    private void validar(Produto produto) {
        List<String> erros = validator.validar(produto);
        if (!erros.isEmpty()) throw new IllegalArgumentException(String.join(" ", erros));
    }
}
