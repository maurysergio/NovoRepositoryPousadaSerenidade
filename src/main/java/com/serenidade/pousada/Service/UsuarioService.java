
package com.serenidade.pousada.Service;



import com.serenidade.pousada.Dao.UsuarioDao;
import com.serenidade.pousada.model.Usuario;

public class UsuarioService {

    private final UsuarioDao usuarioDao;

    public UsuarioService(UsuarioDao usuarioDao) {
        this.usuarioDao = usuarioDao;
    }

    public void cadastrarUsuario(Usuario usuario) {
        if (usuario == null || isVazio(usuario.getNome()) || isVazio(usuario.getLogin()) || isVazio(usuario.getSenha())) {
            throw new IllegalArgumentException("Todos os campos do usuário (nome, login e senha) são obrigatórios.");
        }
        if (isVazio(usuario.getTipo())) {
            usuario.setTipo("Recepcionista");
        }
        if (!usuarioDao.salvar(usuario)) {
            throw new RuntimeException("Não foi possível salvar o usuário no banco de dados.");
        }
    }

    public Usuario autenticar(String login, String senha) {
        if (isVazio(login) || isVazio(senha)) {
            throw new IllegalArgumentException("Informe login e senha para acessar o sistema.");
        }
        Usuario usuario = usuarioDao.autenticar(login, senha);
        if (usuario == null) {
            throw new SecurityException("Login ou senha inválidos.");
        }
        return usuario;
    }

    private boolean isVazio(String valor) {
        return valor == null || valor.trim().isEmpty();
    }
}
