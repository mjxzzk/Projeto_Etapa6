package br.com.pi.app;

import br.com.pi.model.Produto;
import br.com.pi.model.Usuario;
import br.com.pi.repository.*;
import br.com.pi.service.*;
import br.com.pi.validation.*;

public class Main {
    public static void main(String[] args) {
        ProdutoRepository produtoRepo = new ProdutoRepositoryMemoria();
        UsuarioRepository usuarioRepo = new UsuarioRepositoryMemoria();

        ProdutoService produtoService =
                new ProdutoService(produtoRepo, new ProdutoValidator());
        UsuarioService usuarioService =
                new UsuarioService(usuarioRepo, new UsuarioValidator());
        LoginService loginService = new LoginService(usuarioRepo);

        System.out.println("=== TESTES DA ETAPA 6 ===");

        Produto produto = produtoService.cadastrar(
                new Produto(null, "Notebook", "Informática", 10));
        System.out.println("Produto cadastrado: " + produto);

        produtoService.atualizar(produto.getId(),
                new Produto(null, "Notebook Gamer", "Informática", 8));
        System.out.println("Produto atualizado: " +
                produtoService.buscar(produto.getId()));
        System.out.println("Produtos cadastrados: " + produtoService.listar());

        Usuario usuario = usuarioService.cadastrar(
                new Usuario(null, "admin", "1234", "Administrador"));
        System.out.println("Usuário cadastrado: " + usuario);
        System.out.println("Login realizado: " +
                loginService.autenticar("admin", "1234"));

        try {
            produtoService.cadastrar(new Produto(null, "", "", -1));
        } catch (IllegalArgumentException ex) {
            System.out.println("Validação funcionando: " + ex.getMessage());
        }

        produtoService.excluir(produto.getId());
        System.out.println("Produtos após exclusão: " + produtoService.listar());
        System.out.println("=== TESTES CONCLUÍDOS ===");
    }
}
