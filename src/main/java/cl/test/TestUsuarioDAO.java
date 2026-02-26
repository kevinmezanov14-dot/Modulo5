package cl.test;

import cl.hola.web.dao.UsuarioDAO;
import cl.hola.web.model.Usuario;

import java.sql.Date;

public class TestUsuarioDAO {

    public static void main(String[] args) {

        Usuario u = new Usuario(
                "copo",
                "copo@email.com",
                "123456",
                31,
                Date.valueOf("1994-05-10")
        );

        UsuarioDAO dao = new UsuarioDAO();
        dao.insertar(u);
    }
}