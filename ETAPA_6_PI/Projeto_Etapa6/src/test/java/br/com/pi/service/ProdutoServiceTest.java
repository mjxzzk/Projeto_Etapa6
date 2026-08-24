package br.com.pi.service;

import br.com.pi.model.Produto;
import br.com.pi.repository.ProdutoRepository;
import br.com.pi.repository.ProdutoRepositoryMemoria;
import br.com.pi.validation.ProdutoValidator;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class ProdutoServiceTest {

    private ProdutoService service;

    @BeforeEach
    void preparar() {
        ProdutoRepository repository = new ProdutoRepositoryMemoria();
        service = new ProdutoService(repository, new ProdutoValidator());
    }

    @Test
    void deveCadastrarProdutoValido() {
        Produto produto = service.cadastrar(
                new Produto(null, "Mouse", "Periféricos", 15));

        assertNotNull(produto.getId());
        assertEquals("Mouse", produto.getNome());
        assertEquals(1, service.listar().size());
    }

    @Test
    void deveRecusarProdutoComUnidadesNegativas() {
        IllegalArgumentException erro = assertThrows(
                IllegalArgumentException.class,
                () -> service.cadastrar(
                        new Produto(null, "Teclado", "Periféricos", -2)));

        assertTrue(erro.getMessage().contains("não podem ser negativas"));
        assertTrue(service.listar().isEmpty());
    }
}
