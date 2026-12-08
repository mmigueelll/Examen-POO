package cl.pdelivery.purrfectdelivery.utils;

import java.sql.Connection;
import java.sql.DriverManager;

public class Conexion {
    private Connection cone;

    public Conexion() {
        try {
            String url = "jdbc:mysql://localhost:3306/purrrfectdelivery";
            String usuario = "root";
            String contrasena = "";

            cone = DriverManager.getConnection(url, usuario, contrasena);

        } catch ( Exception ex ){
            System.err.println( ex.getMessage() );
        }
    }

    public Connection getCone() {
        return cone;
    }
}
