package org.catedra.Modelos;

import org.catedra.utils.DBUtil;

import java.util.*;
import java.sql.*;

public class MovimientoDao {

    public List<MovimientoInventario> obtenerMovimientosInventario() {
        List<MovimientoInventario> movimientoInventario = new ArrayList<>();

        String sql = "SELECT * FROM lista_movimientoinventario";

        try (Connection con = DBUtil.getConexion();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ResultSet rs = ps.executeQuery();

            while (rs.next()) {
                movimientoInventario.add(mapeoMI(rs));
            }

            return movimientoInventario;
        } catch (SQLException e) {
            System.err.println(e);
        }

        return null;
    }

    public List<MovimientoInventario> obtenerMovimientosEmp(String IDEmpleado) {
        List<MovimientoInventario> movimientoInventario = new ArrayList<>();

        String sql = "SELECT * FROM lista_movimientoinventario WHERE IDEmpleado = ?";

        try (Connection con = DBUtil.getConexion();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, IDEmpleado);
            ResultSet rs = ps.executeQuery();

            while (rs.next()) {
                movimientoInventario.add(mapeoMI(rs));
            }
            return movimientoInventario;

        } catch (SQLException e) {
            System.err.println(e);
        }

        return null;
    }

    public MovimientoInventario obtenerMovimientoID(int id) {
        List<MovimientoInventario> movimientoInventario = new ArrayList<>();

        String sql = "SELECT * FROM lista_movimientoinventario WHERE IDMovimiento = ?";

        try (Connection con = DBUtil.getConexion();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, id);
            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                return mapeoMI(rs);
            }

        } catch (SQLException e) {
            System.err.println(e);
        }

        return null;
    }

    public List<MovimientoInventario> obtenerMovimientoCategoria(String nombreCategoria) {
        List<MovimientoInventario> movimientoInventario = new ArrayList<>();

        String sql = "SELECT * FROM lista_movimientoinventario WHERE NombreCategoria = ?";

        try (Connection con = DBUtil.getConexion();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, nombreCategoria);
            ResultSet rs = ps.executeQuery();

            while (rs.next()) {
                movimientoInventario.add(mapeoMI(rs));
            }

            return movimientoInventario;

        } catch (SQLException e) {
            System.err.println(e);
        }

        return null;
    }

    public List<MovimientoInventario> obtenerMovimientoTipo(String nombreCategoria) {
        List<MovimientoInventario> movimientoInventario = new ArrayList<>();

        String sql = "SELECT * FROM lista_movimientoinventario WHERE TipoMovimiento = ?";

        try (Connection con = DBUtil.getConexion();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, nombreCategoria);
            ResultSet rs = ps.executeQuery();

            while (rs.next()) {
                movimientoInventario.add(mapeoMI(rs));
            }

            return movimientoInventario;

        } catch (SQLException e) {
            System.err.println(e);
        }

        return null;
    }

    public List<MovimientoDetalle> obtenerMovimientoDetalle(int id) {
        List<MovimientoDetalle> movimientoDetalle = new ArrayList<>();

        String sql = "CALL ver_detallesmovimiento(?)";

        try (Connection con = DBUtil.getConexion();
             CallableStatement cs = con.prepareCall(sql)) {

            cs.setInt(1, id);
            ResultSet rs = cs.executeQuery();

            while (rs.next()) {
                movimientoDetalle.add(mapeoMD(rs));
            }

            return movimientoDetalle;

        } catch (SQLException e) {
            System.err.println(e);
        }

        return null;
    }

    public void registrarMovimiento(MovimientoInventario movimiento, List<MovimientoDetalle> movimientoDetalles) {

        String insertMovSql = "INSERT INTO movimientosinvetario (IDEmpleado, IDCategoriaMovimiento, FechaMovimiento) VALUES (?, ?, CURDATE())";


        int idRegistro = 0;

        try (Connection con = DBUtil.getConexion();
             PreparedStatement ps = con.prepareStatement(insertMovSql, Statement.RETURN_GENERATED_KEYS)) {

            ps.setString(1, movimiento.getIdEmpleado());
            ps.setInt(2, movimiento.getIdCategoriaMov());

            int filasR = ps.executeUpdate();

            if (filasR > 0) {
                try (ResultSet rs = ps.getGeneratedKeys()) {
                    if (rs.next()) {
                        idRegistro = rs.getInt(1);
                    }
                }
            }
        } catch (SQLException e) {
            System.err.println(e);
        }

        String insertDetallesMov = "INSERT INTO movimientosdetalles (IDMovimiento, IDProducto, Cantidad, PorcentajeIVA, PrecioUnitario) VALUES (?, ?, ?, ?, ?)";

        try (Connection con = DBUtil.getConexion();
             PreparedStatement ps = con.prepareStatement(insertDetallesMov)) {

            for (MovimientoDetalle m : movimientoDetalles) {

                ps.setInt(1, idRegistro);
                ps.setString(2, m.getIdProducto());
                ps.setInt(3, m.getCantidad());
                ps.setDouble(4, m.getPorcentajeIVA());
                ps.setDouble(5, m.getPrecioUnitario());

                ps.executeUpdate();
            }

        } catch (SQLException e) {
            System.out.println(e);
        }
    }

    private MovimientoInventario mapeoMI(ResultSet rs) throws SQLException {
        MovimientoInventario movimientoInventario = new MovimientoInventario();

        movimientoInventario.setId(rs.getInt("IDMovimiento"));
        movimientoInventario.setIdEmpleado(rs.getString("IDEmpleado"));
        movimientoInventario.setCategoriaMov(rs.getString("NombreCategoria"));
        movimientoInventario.setTipoMov(rs.getString("TipoMovimiento"));
        movimientoInventario.setNombreEmpleado(rs.getString("Nombres"));
        movimientoInventario.setFechaMovimiento(rs.getDate("FechaMovimiento"));

        return movimientoInventario;
    }

    public HashMap<Integer, Double> obtenerEntradasAnio(String fecha){

        HashMap<Integer, Double> entradas = new HashMap<>();

        String sql = "SELECT MONTH(MI.FechaMovimiento) AS Mes, SUM(MD.Total) AS Total FROM movimientosinvetario MI INNER JOIN movimientosdetalles MD ON MI.IDMovimiento = MD.IDMovimiento INNER JOIN categoriasmovimiento C ON C.IDCategoriaMovimiento =   Mi.IDCategoriaMovimiento WHERE C.TipoMovimiento = 'ENTRADA' AND YEAR(MI.FechaMovimiento) = ? GROUP BY MONTH(MI.FechaMovimiento)";

        try (Connection con = DBUtil.getConexion();
             PreparedStatement ps = con.prepareStatement(sql)) {


                ps.setString(1, fecha);

                ResultSet rs = ps.executeQuery();

                while(rs.next()){
                    entradas.put(rs.getInt("Mes"), rs.getDouble("Total"));
                }

                return entradas;

        } catch (SQLException e) {
            System.out.println(e);
        }

        return  null;
    }

    public HashMap<Integer, Double> obtenerSalidasAnio(String fecha){

        HashMap<Integer, Double> entradas = new HashMap<>();

        String sql = "SELECT MONTH(MI.FechaMovimiento) AS Mes, SUM(MD.Total) AS Total FROM movimientosinvetario MI INNER JOIN movimientosdetalles MD ON MI.IDMovimiento = MD.IDMovimiento INNER JOIN categoriasmovimiento C ON C.IDCategoriaMovimiento =   Mi.IDCategoriaMovimiento WHERE C.TipoMovimiento = 'SALIDA' AND YEAR(MI.FechaMovimiento) = ? GROUP BY MONTH(MI.FechaMovimiento)";

        try (Connection con = DBUtil.getConexion();
             PreparedStatement ps = con.prepareStatement(sql)) {


            ps.setString(1, fecha);

            ResultSet rs = ps.executeQuery();

            while(rs.next()){
                entradas.put(rs.getInt("Mes"), rs.getDouble("Total"));
            }

            return entradas;

        } catch (SQLException e) {
            System.out.println(e);
        }

        return  null;
    }

    private MovimientoDetalle mapeoMD(ResultSet rs) throws SQLException {
        MovimientoDetalle movimientoDetalle = new MovimientoDetalle();

        movimientoDetalle.setIdMovimiento(rs.getInt("IDMovimientoDetalles"));
        movimientoDetalle.setIdProducto(rs.getString("IDProducto"));
        movimientoDetalle.setIdMovimiento(rs.getInt("IDMovimiento"));
        movimientoDetalle.setCantidad(rs.getInt("Cantidad"));
        movimientoDetalle.setPrecioUnitario(rs.getDouble("PrecioUnitario"));
        movimientoDetalle.setNombreProducto(rs.getString("Nombre"));
        movimientoDetalle.setSubTotal(rs.getDouble("SubTotal"));
        movimientoDetalle.setPorcentajeIVA(rs.getDouble("PorcentajeIVA"));
        movimientoDetalle.setIVA(rs.getDouble("IVA"));
        movimientoDetalle.setTotal(rs.getDouble("Total"));

        return movimientoDetalle;
    }

}
