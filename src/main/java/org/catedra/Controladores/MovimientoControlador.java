package org.catedra.Controladores;

import java.util.*;
import org.catedra.Modelos.MovimientoDao;
import org.catedra.Modelos.MovimientoDetalle;
import org.catedra.Modelos.MovimientoInventario;

public class MovimientoControlador {
    private MovimientoDao dao;

    public  MovimientoControlador(){
        dao = new MovimientoDao();
    }

    public List<MovimientoInventario> listarMovimientos(){
        return dao.obtenerMovimientosInventario();
    }

    public List<MovimientoInventario> obtenerMovimientosInventarioEmp(String IDEmpleado){
        return dao.obtenerMovimientosEmp(IDEmpleado);
    }

    public MovimientoInventario obtenerMovimientoInventarioID(int id){
        return dao.obtenerMovimientoID(id);
    }

    public List<MovimientoDetalle> obtenerDetallesMovimiento(int id){
        return  dao.obtenerMovimientoDetalle(id);
    }

    public List<MovimientoInventario> obtenerMovimientoCategoria(String nomCategoriaMov){
        return dao.obtenerMovimientoCategoria(nomCategoriaMov);
    }

    public List<MovimientoInventario> obtenerMovimientoTipo(String nomTipoMov){
        return  dao.obtenerMovimientoTipo(nomTipoMov);
    }

    public void registrarMovimiento(MovimientoInventario movimiento, List<MovimientoDetalle> movimientoDetalles){
        dao.registrarMovimiento(movimiento, movimientoDetalles);
    }

    public HashMap<Integer, Double> obtenerEntradasAnio(String anio){
        return  dao.obtenerEntradasAnio(anio);
    }

    public HashMap<Integer, Double> obtenerSalidasAnio(String anio){
        return dao.obtenerSalidasAnio(anio);
    }
}
