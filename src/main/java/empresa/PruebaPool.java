package empresa;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class PruebaPool {
    public static void main(String[] args) {
        String sql = "SELECT nombre FROM empleados";

        // Obtiene 3 conexiones distintas del pool y ejecuta la consulta en cada una
        for (int i = 1; i <= 3; i++) {
            try (Connection conn = ConexionPool.getConnection();
                 PreparedStatement ps = conn.prepareStatement(sql);
                 ResultSet rs = ps.executeQuery()) {

                System.out.println("Conexion " + i + " - Nombres:");
                while (rs.next()) {
                    System.out.println("  " + rs.getString("nombre"));
                }

            } catch (SQLException e) {
                System.err.println("Error en conexión/consulta: " + e.getMessage());
                e.printStackTrace();
            }
        }

        // Opcional: cerrar el pool al final de la aplicación
        ConexionPool.closeDataSource();
    }
}