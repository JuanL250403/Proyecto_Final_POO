package org.catedra.utils;

import org.catedra.Modelos.Empleado;

public class GestionSesion {
    private  Empleado empleadoActual;
    private static GestionSesion instancia;

    public void inicioSesion(Empleado empleado){
        this.empleadoActual = empleado;
    }

    private GestionSesion(){

    }
    public static GestionSesion getInstancia(){
        if(instancia == null){
            instancia = new GestionSesion();
        }
        return instancia;
    }

    public void cierreSesion(){
        this.empleadoActual = null;
    }

    public Empleado getEmpleadoActual(){
        return empleadoActual;
    }


}
