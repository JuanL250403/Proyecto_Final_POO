package org.catedra.Modelos;

import java.util.Date;
import java.util.List;

public class MovimientoInventario {
    private int id;
    private String idEmpleado;
    private String nombreEmpleado;
    private int idCategoriaMov;
    private String categoriaMov;
    private String tipoMov;
    private Date FechaMovimiento;
    private List<MovimientoDetalle> detalles;

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getIdEmpleado() {
        return idEmpleado;
    }

    public void setIdEmpleado(String idEmpleado) {
        this.idEmpleado = idEmpleado;
    }

    public String getNombreEmpleado() {
        return nombreEmpleado;
    }

    public void setNombreEmpleado(String nombreEmpleado) {
        this.nombreEmpleado = nombreEmpleado;
    }

    public int getIdCategoriaMov() {
        return idCategoriaMov;
    }

    public void setIdCategoriaMov(int idCategoriaMov) {
        this.idCategoriaMov = idCategoriaMov;
    }

    public String getCategoriaMov() {
        return categoriaMov;
    }

    public void setCategoriaMov(String categoriaMov) {
        this.categoriaMov = categoriaMov;
    }

    public Date getFechaMovimiento() {
        return FechaMovimiento;
    }

    public void setFechaMovimiento(Date fechaMovimiento) {
        FechaMovimiento = fechaMovimiento;
    }

    public String getTipoMov() {
        return tipoMov;
    }

    public void setTipoMov(String tipoMov) {
        this.tipoMov = tipoMov;
    }

    public List<MovimientoDetalle> getDetalles() {
        return detalles;
    }

    public void setDetalles(List<MovimientoDetalle> detalles) {
        this.detalles = detalles;
    }
}
