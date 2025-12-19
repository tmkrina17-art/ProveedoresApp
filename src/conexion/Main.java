package conexion;

import java.sql.Connection;
import modelo.ConexionBD;

public class Main {
    public static void main(String[] args) {
        try {
            Connection con = ConexionBD.conectar();
            System.out.println("✅ Conexión exitosa");
            con.close();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}