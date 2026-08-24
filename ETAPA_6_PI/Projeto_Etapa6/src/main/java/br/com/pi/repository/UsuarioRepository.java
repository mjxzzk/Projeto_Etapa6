package br.com.pi.repository;

import br.com.pi.model.Usuario;
import java.util.List;
import java.util.Optional;

public interface UsuarioRepository {
    Usuario salvar(Usuario usuario);
    Optional<Usuario> buscarPorId(Integer id);
    Optional<Usuario> buscarPorNomeESenha(String nome, String senha);
    List<Usuario> listarTodos();
    void excluir(Integer id);
}
