package dao;

import java.sql.*;
import java.util.ArrayList;
import modelo.Proveedor;
import modelo.ConexionBD;

public class ProveedorDAO {

    public void insertar(Proveedor p) throws Exception {
        String sql = "INSERT INTO proveedor(nombre, telefono, email, usuario, contrasena) VALUES (?,?,?,?,?)";

        Connection con = ConexionBD.conectar();
        PreparedStatement ps = con.prepareStatement(sql);

        ps.setString(1, p.getNombre());
        ps.setString(2, p.getTelefono());
        ps.setString(3, p.getEmail());
        ps.setString(4, p.getUsuario());
        ps.setString(5, p.getContrasena());
        

        ps.executeUpdate();
        ps.close();
        con.close();
    }

public ArrayList<Proveedor> listar() throws Exception {

    ArrayList<Proveedor> lista = new ArrayList<>();

    String sql = "SELECT * FROM proveedor";

    Connection con = ConexionBD.conectar();
    PreparedStatement ps = con.prepareStatement(sql);
    ResultSet rs = ps.executeQuery();

    while (rs.next()) {
        Proveedor p = new Proveedor(
            rs.getInt("id_proveedor"),
            rs.getString("nombre"),
            rs.getString("telefono"),
            rs.getString("email"),
            rs.getString("usuario"),
            rs.getString("contrasena")
        );
        lista.add(p);
    }

    rs.close();
    ps.close();
    con.close();

    return lista;
}

public void actualizar(Proveedor p) throws Exception {

    String sql = "UPDATE proveedor SET "
               + "nombre=?, telefono=?, email=?, usuario=?, contrasena=? "
               + "WHERE id_proveedor=?";

    Connection con = ConexionBD.conectar();
    PreparedStatement ps = con.prepareStatement(sql);

    ps.setString(1, p.getNombre());
    ps.setString(2, p.getTelefono());
    ps.setString(3, p.getEmail());
    ps.setString(4, p.getUsuario());
    ps.setString(5, p.getContrasena());
    ps.setInt(6, p.getId());

    ps.executeUpdate();

    ps.close();
    con.close();
}

public void eliminar(int id_proveedor) throws Exception {

    String sql = "DELETE FROM proveedor WHERE id_proveedor=?";

    Connection con = ConexionBD.conectar();
    PreparedStatement ps = con.prepareStatement(sql);

    ps.setInt(1, id_proveedor);
    ps.executeUpdate();

    ps.close();
    con.close();
}
}

