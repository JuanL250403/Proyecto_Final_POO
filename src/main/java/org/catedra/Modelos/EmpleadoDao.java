package org.catedra.Modelos;

import org.catedra.utils.DBUtil;

import java.sql.*;
import java.util.HashMap;

public class EmpleadoDao {

    private static HashMap<Integer, String> cargos = new HashMap<Integer, String>();

    public Empleado obtenerEmpleado(Empleado empleado){
        String sql = "SELECT E.*, C.NombreCargo FROM empleados E INNER JOIN cargosempleados C ON E.IDCargo = C.IDCargo WHERE IDEmpleado = ? AND Contrasenia = ?" ;
        try(Connection con = DBUtil.getConexion();
            PreparedStatement ps = con.prepareStatement(sql)){
                ps.setString(1, empleado.getId().toLowerCase());
                ps.setString(2, empleado.getContrasenia());

                ResultSet rs = ps.executeQuery();

                if(rs.next()){
                    empleado.setCargo(rs.getString("NombreCargo"));
                    empleado.setNombre(rs.getString("Nombres"));
                    return empleado;
                }
        }   catch(SQLException e){
            System.err.println("error al momento de obtener empleado" + e);
        }
        return null;
    }

    public boolean registrarEmpleado(Empleado empleado) {

        String sql = "INSERT INTO empleados(IDEmpleado, Nombres, Contrasenia, IDCargo) VALUES (?,?,?,?)";
        try(Connection con = DBUtil.getConexion();
            PreparedStatement ps = con.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)){
            ps.setString(1, empleado.getId());
            ps.setString(2, empleado.getNombre());
            ps.setString(3, empleado.getContrasenia());
            ps.setInt(4, empleado.getIdCargo());

            int afectado = ps.executeUpdate();

            if(afectado == 0){
                return false;
            }
        }
        catch (SQLException e){
            System.err.println("error al momento de obtener productos " + e);
        }

        return true;
    }
}
