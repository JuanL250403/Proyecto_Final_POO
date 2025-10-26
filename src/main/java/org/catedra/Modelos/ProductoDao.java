package org.catedra.Modelos;

import org.catedra.utils.DBUtil;

import java.sql.*;
import java.util.*;

public class ProductoDao {

    public List<Producto> listarProductos(){
        List<Producto> listaProd = new ArrayList<>();
        String sql = "SELECT * FROM listado_productos WHERE Activo = 1";

        try(Connection con = DBUtil.getConexion();
            PreparedStatement ps = con.prepareStatement(sql)){

            ResultSet rs = ps.executeQuery();

            while (rs.next()){
                listaProd.add(mapeo(rs));
            }

        } catch (SQLException e) {
            System.err.println("error al momento de obtener productos " + e);
        }
        return listaProd;
    }

    public List<Producto> listarProductosMarca(String nombreMarca){
        List<Producto> listaProd = new ArrayList<>();
        String sql = "SELECT * FROM listado_productos WHERE Activo = 1 AND NombreMarca = ?";

        try(Connection con = DBUtil.getConexion();
            PreparedStatement ps = con.prepareStatement(sql)){
            ps.setString(1, nombreMarca);

            ResultSet rs = ps.executeQuery();

            while (rs.next()){
                listaProd.add(mapeo(rs));
            }

        } catch (SQLException e){
            System.err.println("error al momento de obtener productos " + e);
        }

        return listaProd;
    }

    public List<Producto> listarProductosCategoria(String nombreCategoria){
        List<Producto> listaProd = new ArrayList<>();
        String sql = "SELECT * FROM listado_productos WHERE Activo = 1 AND NombreCategoria = ?";

        try(Connection con = DBUtil.getConexion();
            PreparedStatement ps = con.prepareStatement(sql)){
            ps.setString(1, nombreCategoria);

            ResultSet rs = ps.executeQuery();

            while (rs.next()){
                listaProd.add(mapeo(rs));
            }

        } catch (SQLException e){
            System.err.println("error al momento de obtener productos " + e);
        }

        return listaProd;
    }

    public Producto obtenerProducto(String idProducto){
        String sql = "SELECT * FROM listado_productos WHERE Activo = 1 AND IDProducto = ?";

        try (Connection con = DBUtil.getConexion();
            PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, idProducto);

            ResultSet rs = ps.executeQuery();

            if(rs.next()){
                return mapeo(rs);
            }
        }
        catch (SQLException e){
            System.err.println("error al momento de obtener productos " + e);
        }
        return null;
    }

    public boolean registrarProducto(Producto producto){
        String sql = "INSERT INTO productos (IDProducto, PrecioUnitario, PrecioVenta, Cantidad, CantidadMinima, Activo, Nombre, IDMarca, IDCategoria, IDProveedor) VALUES (?,?,?,?,?,1,?,?,?,?)";

        try(Connection con = DBUtil.getConexion();
            PreparedStatement ps = con.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)){

            ps.setString(1, producto.getId());
            ps.setDouble(2, producto.getPrecioUnitario());
            ps.setDouble(3, producto.getPrecioVenta());
            ps.setInt(4, producto.getCantidad());
            ps.setInt(5, producto.getCantidadMinima());
            ps.setString(6, producto.getNombre());
            ps.setInt(7, producto.getIdCategoria());
            ps.setInt(8, producto.getIdCategoria());
            ps.setInt(9, producto.getIdProveedor());

            int registrado = ps.executeUpdate();

            if(registrado == 0){
                return false;
            }
        } catch (SQLException e){

        }

        return true;
    }

    public boolean editarProducto(Producto producto){
        String sql = "UPDATE productos SET PrecioUnitario = ? , PrecioVenta = ?,CantidadMinima = ?, Nombre = ?, IDMarca = ?, IDCategoria = ?, IDProveedor = ? WHERE IDProducto = ?";

        try(Connection con = DBUtil.getConexion();
            PreparedStatement ps = con.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)){

            ps.setDouble(1, producto.getPrecioUnitario());
            ps.setDouble(2, producto.getPrecioVenta());
            ps.setInt(3, producto.getCantidadMinima());
            ps.setString(4, producto.getNombre());
            ps.setInt(5, producto.getIdMarca());
            ps.setInt(6, producto.getIdCategoria());
            ps.setInt(7, producto.getIdProveedor());

            ps.setString(8, producto.getId());
            int actualziado = ps.executeUpdate();

            if(actualziado == 0){
                return false;
            }

        } catch (SQLException e){
            System.out.println(e);
        }

        return true;
    }

    public void elimiarProducto(String idProducto){
        String sql = "UPDATE productos SET Activo = 0 WHERE IDProducto = ?";

        try(Connection con = DBUtil.getConexion();
            PreparedStatement ps = con.prepareStatement(sql)){

            ps.setString(1, idProducto);

            ps.executeUpdate();

        } catch (SQLException e){
            System.err.println("error al momento de eliminar productos " + e);
        }

    }

    public List<Producto> bajaExistencia(){
        List<Producto> productosAlerta = new ArrayList<>();

        String sql = "SELECT * FROM listado_productos WHERE Cantidad <= CantidadMinima AND Activo = 1";

        try(Connection con = DBUtil.getConexion();
            PreparedStatement ps = con.prepareStatement(sql)){

            ResultSet rs = ps.executeQuery();

            while(rs.next()){
                productosAlerta.add(mapeo(rs));
            }

        } catch (SQLException e){

        }

        return productosAlerta;
    }

    private Producto mapeo(ResultSet rs) throws SQLException{
        Producto producto = new Producto();

        producto.setId(rs.getString("IDProducto"));
        producto.setNombre(rs.getString("Nombre"));
        producto.setMarca(rs.getString("NombreMarca"));
        producto.setCategoria(rs.getString("NombreCategoria"));
        producto.setProveedor(rs.getString("NombreCompania"));
        producto.setPrecioUnitario(rs.getDouble("PrecioUnitario"));
        producto.setPrecioVenta(rs.getDouble("PrecioVenta"));
        producto.setCantidad(rs.getInt("Cantidad"));
        producto.setCantidadMinima(rs.getInt("CantidadMinima"));
        producto.setValorTotal(rs.getDouble("ValorTotal"));

        return producto;
    }
}
