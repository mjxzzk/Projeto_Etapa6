package br.com.pi.validation;

import br.com.pi.model.Usuario;
import java.util.ArrayList;
import java.util.List;

public class UsuarioValidator {
    public List<String> validar(Usuario usuario) {
        List<String> erros = new ArrayList<>();
        if (usuario == null) {
            erros.add("Usuário não informado.");
            return erros;
        }
        if (usuario.getNome() == null || usuario.getNome().trim().isEmpty())
            erros.add("O nome é obrigatório.");
        if (usuario.getSenha() == null || usuario.getSenha().trim().isEmpty())
            erros.add("A senha é obrigatória.");
        if (usuario.getTipoUsuario() == null || usuario.getTipoUsuario().trim().isEmpty())
            erros.add("O tipo de usuário é obrigatório.");
        return erros;
    }
}
