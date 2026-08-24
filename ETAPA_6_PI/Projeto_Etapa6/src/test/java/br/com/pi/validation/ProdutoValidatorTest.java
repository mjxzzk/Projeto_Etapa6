package br.com.pi.validation;

import br.com.pi.model.Produto;
import java.util.List;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class ProdutoValidatorTest {

    private final ProdutoValidator validator = new ProdutoValidator();

    @Test
    void produtoValidoNaoDeveGerarErros() {
        Produto produto = new Produto(null, "Notebook", "Informática", 10);

        List<String> erros = validator.validar(produto);

        assertTrue(erros.isEmpty());
    }

    @Test
    void produtoInvalidoDeveGerarErros() {
        Produto produto = new Produto(null, "", "", -1);

        List<String> erros = validator.validar(produto);

        assertEquals(3, erros.size());
        assertTrue(erros.contains("O nome do produto é obrigatório."));
        assertTrue(erros.contains("A categoria é obrigatória."));
        assertTrue(erros.contains("As unidades devem ser informadas e não podem ser negativas."));
    }
}
