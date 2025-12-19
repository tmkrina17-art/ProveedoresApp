package vista;

import dao.ProveedorDAO;
import modelo.Proveedor;

public class Main {

    public static void main(String[] args) {

        try {
            ProveedorDAO dao = new ProveedorDAO();

            // 
            Proveedor p = new Proveedor(
                1, 
                "Proveedor Actualizado",
                "3105556677",
                "actualizado@mail.com",
                "usuarioNuevo",
                "claveNueva"
            );

            
            dao.actualizar(p);

            System.out.println("✅ Proveedor actualizado correctamente");

        } catch (Exception e) {
            System.out.println("❌ Error al actualizar proveedor");
            e.printStackTrace();
        }
    }
}



