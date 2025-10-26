package org.catedra.Controladores;

import org.catedra.Modelos.Empleado;
import org.catedra.Modelos.EmpleadoDao;
import org.catedra.utils.GestionSesion;

public class EmpleadoControlador {
    private EmpleadoDao dao;
    private GestionSesion sesionActual;

    public EmpleadoControlador(){
        this.dao = new EmpleadoDao();
        sesionActual = GestionSesion.getInstancia();
    }

    public boolean inicioSesion(String idEmpleado, String contrasenia){
        Empleado empleado = new Empleado();
        empleado.setId(idEmpleado.toUpperCase());
        empleado.setContrasenia(contrasenia);

        Empleado sesion = dao.obtenerEmpleado(empleado);

        if(sesion == null){
            return false;
        }

        sesionActual.inicioSesion(sesion);

        return true;
    }

    public void registrarEmpleado(Empleado empleado){
        dao.registrarEmpleado(empleado);
    }

    public void cerrarSesion(){
        sesionActual.cierreSesion();
    }
}
