package br.com.pi.repository;

import br.com.pi.model.Usuario;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class UsuarioRepositoryMemoria implements UsuarioRepository {
    private final List<Usuario> usuarios = new ArrayList<>();
    private int proximoId = 1;

    @Override
    public Usuario salvar(Usuario usuario) {
        if (usuario.getId() == null) {
            usuario.setId(proximoId++);
            usuarios.add(usuario);
        } else {
            excluir(usuario.getId());
            usuarios.add(usuario);
        }
        return usuario;
    }

    @Override
    public Optional<Usuario> buscarPorId(Integer id) {
        return usuarios.stream().filter(u -> u.getId().equals(id)).findFirst();
    }

    @Override
    public Optional<Usuario> buscarPorNomeESenha(String nome, String senha) {
        return usuarios.stream()
                .filter(u -> u.getNome().equals(nome) && u.getSenha().equals(senha))
                .findFirst();
    }

    @Override
    public List<Usuario> listarTodos() {
        return new ArrayList<>(usuarios);
    }

    @Override
    public void excluir(Integer id) {
        usuarios.removeIf(u -> u.getId().equals(id));
    }
}
