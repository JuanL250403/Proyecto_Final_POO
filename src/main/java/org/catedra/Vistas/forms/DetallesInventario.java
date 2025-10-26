package org.catedra.Vistas.forms;

import org.catedra.Controladores.EmpleadoControlador;
import org.catedra.utils.GestionSesion;

import javax.swing.*;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;

public class DetallesInventario extends JFrame {
    private JPanel pnlSalida;
    private JPanel pnlEncabezado;
    private JButton btnMenu;
    private JLabel lblUsuario;
    private JLabel lblRol;
    private JPanel pnlmenu;
    private JButton btnRSalidas;
    private JButton btnRUsuario;
    private JPanel pnlDatos;
    private JButton btnRegistroEH;
    private JButton btnRegistrarProd;
    private JButton btnRegistroSH;
    private JButton btnListado;
    private JPanel pnlDetallesI;
    private JButton btnREntradas;
    private JButton btnEstadisticas;
    private JButton btncerrarSesión;
    private JButton btnInicio;
    private JButton btnAlertas;

    private GestionSesion sesionActual;
    private EmpleadoControlador controlador;



    public DetallesInventario(){
        sesionActual = GestionSesion.getInstancia();
        controlador = new EmpleadoControlador();

        initVista();

        btnMenu.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {
                if(pnlmenu.isVisible()){
                    pnlmenu.setVisible(false);
                    return;
                }
                pnlmenu.setVisible(true);
            }
        });
        //Menu botones listeners
        btnInicio.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {
                accederInicio();
            }
        });
        btnREntradas.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {
                acederREntradas();
            }
        });

        btnEstadisticas.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {
                accederInformeEsta();
            }
        });
        btnRUsuario.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {
                accederRegistroU();
            }
        });
        btncerrarSesión.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {
                cierreSesion();
            }
        });
        btnListado.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {

            }
        });

        btnListado.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {
                accederListadoProd();
            }
        });
        btnRegistroEH.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {
                accederEntradasH();
            }
        });
        btnRegistrarProd.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {
                accederRegistroProd();
            }
        });
        btnAlertas.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {
                accederAlertas();
            }
        });
    }

    private void initVista(){
        this.setContentPane(pnlDetallesI);
        this.setExtendedState(JFrame.MAXIMIZED_BOTH);
        this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        this.setTitle("Detalles de inventario");

        pnlmenu.setVisible(false);

        String nivelPrivilegio = sesionActual.getEmpleadoActual().getCargo();

        lblUsuario.setText(sesionActual.getEmpleadoActual().getNombre());
        lblRol.setText(nivelPrivilegio);

        switch (nivelPrivilegio){
            case "vendedor":
                btnRUsuario.setVisible(false);
                btnRegistroEH.setVisible(false);
                btnRegistrarProd.setVisible(false);
                break;
            case "almacenista" :
                btnRUsuario.setVisible(false);
                break;
        }
    }


    private void accederListadoProd(){
        new ListadoProductos().setVisible(true);
        this.dispose();
    }


    private void accederEntradasH(){
        new ListadoMovimientos().setVisible(true);
        this.dispose();
    }

    private void accederRegistroProd(){
        new RegistroProducto().setVisible(true);
        this.dispose();
    }

    private void accederAlertas(){
        new Notificaciones().setVisible(true);
        this.dispose();
    }

    //Acciones para botones de menu
    private void accederInicio(){
        new MenuPrincipal().setVisible(true);
        this.dispose();
    }

    private void accederRSalidas(){
        new RegistroMovimientos().setVisible(true);
        this.dispose();
    }

    private void acederREntradas(){
        new RegistroMovimientos().setVisible(true);
        this.dispose();
    }


    private void accederInformeEsta(){
        new InformeEstadistico().setVisible(true);
        this.dispose();
    }

    private void accederRegistroU(){
        new RegistroUsuario().setVisible(true);
        this.dispose();
    }

    private void cierreSesion(){
        new Loggin().setVisible(true);
        this.dispose();
        controlador.cerrarSesion();
    }
}
