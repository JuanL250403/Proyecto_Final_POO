package org.catedra.Controladores;

import org.catedra.Modelos.*;
import java.util.*;

public class ProductosControlador {
    ProductoDao dao;

    public ProductosControlador(){
        dao = new ProductoDao();
    }

    public List<Producto> listarProductos(){
        return dao.listarProductos();
    }

    public List<Producto> listarProductosMarca(String marca){
        return dao.listarProductosMarca(marca);
    }

    public List<Producto> listarProductosCategoria(String cateogoria){
        return dao.listarProductosCategoria(cateogoria);
    }

    public Producto obtenerProducto(String idProducto){
        return dao.obtenerProducto(idProducto);
    }

    public boolean registrarProductos(List<Producto> productos){
        if(productos.isEmpty()){
            return false;
        }

        boolean creado = false;
        for(Producto producto : productos){
            creado = dao.registrarProducto(producto);
        }

        return creado;
    }

    public boolean editarProductos(Producto producto){
        return dao.editarProducto(producto);
    }

    public void eliminarProducto(String idProducto){
        dao.elimiarProducto(idProducto);
    }

    public List<Producto> alertaExistencia(){
        return dao.bajaExistencia();
    }
}
