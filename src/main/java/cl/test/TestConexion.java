package cl.test;

import cl.hola.web.util.Conexion;
import java.sql.Connection;
import java.sql.SQLException;

public class TestConexion {

    public static void main(String[] args) throws SQLException {

        Connection con = Conexion.getConexion();

        if (con != null) {
            System.out.println("Conexión OK");
        } else {
            System.out.println("No se pudo conectar");
        }
    }
}