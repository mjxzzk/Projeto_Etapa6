package br.com.pi.service;

import br.com.pi.model.Usuario;
import br.com.pi.repository.UsuarioRepository;
import br.com.pi.repository.UsuarioRepositoryMemoria;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class LoginServiceTest {

    private LoginService loginService;

    @BeforeEach
    void preparar() {
        UsuarioRepository repository = new UsuarioRepositoryMemoria();
        repository.salvar(new Usuario(null, "admin", "1234", "Administrador"));
        loginService = new LoginService(repository);
    }

    @Test
    void deveAutenticarCredenciaisValidas() {
        Usuario usuario = loginService.autenticar("admin", "1234");

        assertEquals("admin", usuario.getNome());
        assertEquals("Administrador", usuario.getTipoUsuario());
    }

    @Test
    void deveRecusarCredenciaisInvalidas() {
        IllegalArgumentException erro = assertThrows(
                IllegalArgumentException.class,
                () -> loginService.autenticar("admin", "senha-errada"));

        assertEquals("Usuário ou senha inválidos.", erro.getMessage());
    }
}
