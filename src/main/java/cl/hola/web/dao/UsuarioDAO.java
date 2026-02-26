package cl.hola.web.dao;

import cl.hola.web.model.Usuario;
import cl.hola.web.util.Conexion;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

public class UsuarioDAO {

    // INSERTAR USUARIO
    public boolean insertar(Usuario usuario) {

        String sql = "INSERT INTO usuarios(nick,email,password,edad,fecha_nacimiento) VALUES (?,?,?,?,?)";

        try (Connection con = Conexion.getConexion();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, usuario.getNick());
            ps.setString(2, usuario.getEmail());
            ps.setString(3, usuario.getPassword());
            ps.setInt(4, usuario.getEdad());
            ps.setDate(5, usuario.getFechaNacimiento());

            ps.executeUpdate();
            return true;

        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }

    // VERIFICAR SI EMAIL EXISTE (para evitar duplicados en registro)
    public boolean existeEmail(String email) {

        String sql = "SELECT id FROM usuarios WHERE email=?";

        try (Connection con = Conexion.getConexion();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, email);

            try (ResultSet rs = ps.executeQuery()) {
                return rs.next();
            }

        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }

    // 🔐 VALIDAR LOGIN CONTRA LA BASE DE DATOS
    public Usuario obtenerPorLogin(String email, String password) {

        String sql = "SELECT nick, email, edad, fecha_nacimiento FROM usuarios WHERE email=? AND password=?";

        try (Connection con = Conexion.getConexion();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, email);
            ps.setString(2, password);

            try (ResultSet rs = ps.executeQuery()) {

                if (rs.next()) {
                    Usuario u = new Usuario();
                    u.setNick(rs.getString("nick"));
                    u.setEmail(rs.getString("email"));
                    u.setEdad(rs.getInt("edad"));
                    u.setFechaNacimiento(rs.getDate("fecha_nacimiento"));
                    return u; // usuario encontrado
                }
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return null; // login incorrecto
    }
}