package br.com.pi.service;

import br.com.pi.model.Usuario;
import br.com.pi.repository.UsuarioRepository;
import br.com.pi.validation.UsuarioValidator;
import java.util.List;

public class UsuarioService {
    private final UsuarioRepository repository;
    private final UsuarioValidator validator;

    public UsuarioService(UsuarioRepository repository, UsuarioValidator validator) {
        this.repository = repository;
        this.validator = validator;
    }

    public Usuario cadastrar(Usuario usuario) {
        validar(usuario);
        return repository.salvar(usuario);
    }

    public Usuario buscar(Integer id) {
        return repository.buscarPorId(id)
                .orElseThrow(() -> new IllegalArgumentException("Usuário não encontrado."));
    }

    public List<Usuario> listar() { return repository.listarTodos(); }

    public void excluir(Integer id) {
        buscar(id);
        repository.excluir(id);
    }

    private void validar(Usuario usuario) {
        List<String> erros = validator.validar(usuario);
        if (!erros.isEmpty()) throw new IllegalArgumentException(String.join(" ", erros));
    }
}
