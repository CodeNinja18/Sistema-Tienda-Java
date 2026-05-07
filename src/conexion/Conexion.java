package conexion;

import java.sql.Connection;
import java.sql.DriverManager;

public class Conexion {

    public static Connection getConectar() {
        Connection cn = null;
        try {
            String url = "jdbc:mysql://localhost:3307/tienda";
            String user = "root";
            String password = "";

            cn = DriverManager.getConnection(url, user, password);
            //System.out.println("Conexion exitosa");
        } catch (Exception e) {
            System.out.println("error" + e.getMessage());
        }
        return cn;
    }
}
