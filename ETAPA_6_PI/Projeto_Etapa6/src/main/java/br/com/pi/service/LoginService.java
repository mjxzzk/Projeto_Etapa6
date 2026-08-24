package br.com.pi.service;

import br.com.pi.model.Usuario;
import br.com.pi.repository.UsuarioRepository;

public class LoginService {
    private final UsuarioRepository repository;

    public LoginService(UsuarioRepository repository) {
        this.repository = repository;
    }

    public Usuario autenticar(String nome, String senha) {
        if (nome == null || nome.isBlank() || senha == null || senha.isBlank())
            throw new IllegalArgumentException("Nome e senha são obrigatórios.");
        return repository.buscarPorNomeESenha(nome, senha)
                .orElseThrow(() -> new IllegalArgumentException("Usuário ou senha inválidos."));
    }
}
