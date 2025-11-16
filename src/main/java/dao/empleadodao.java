package dao;

import java.sql.Connection;
import java.sql.Statement;
import java.sql.ResultSet;
import java.sql.PreparedStatement;
import java.sql.CallableStatement;
import static com.miempresa.config.Conexion.*;

public class empleadodao{

    // 1️⃣ Listar todos los empleados usando Statement
    public void listarEmpleados() {
        String sql = "SELECT * FROM empleados";
        try (Connection con = getConexion();
             Statement st = con.createStatement();
             ResultSet rs = st.executeQuery(sql)) {

            while (rs.next()) {
                System.out.println("ID: " + rs.getInt("id")
                        + " - Nombre: " + rs.getString("nombre")
                        + " - Salario: " + rs.getDouble("salario"));
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // 2️⃣ Buscar empleado por ID usando PreparedStatement
    public void empleadoPorId(int id) {
        String sql = "SELECT * FROM empleados WHERE id = ?";
        try (Connection con = getConexion();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, id);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    System.out.println("Empleado: " + rs.getString("nombre")
                            + " - Salario: " + rs.getDouble("salario"));
                } else {
                    System.out.println("Empleado no encontrado con ID: " + id);
                }
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // 3️⃣ Llamar al procedimiento almacenado usando CallableStatement
    public void obtenerEmpleadoProcedimiento(int id) {
        String sql = "{CALL obtener_empleado(?)}";
        try (Connection con = getConexion();
             CallableStatement cs = con.prepareCall(sql)) {

            cs.setInt(1, id);
            try (ResultSet rs = cs.executeQuery()) {
                if (rs.next()) {
                    System.out.println("Empleado (proc): " + rs.getString("nombre")
                            + " - Salario: " + rs.getDouble("salario"));
                } else {
                    System.out.println("Empleado no encontrado con ID: " + id);
                }
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
