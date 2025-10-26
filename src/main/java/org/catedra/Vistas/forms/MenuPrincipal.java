package org.catedra.Vistas.forms;

import org.catedra.Controladores.EmpleadoControlador;
import org.catedra.utils.GestionSesion;

import javax.swing.*;
import java.awt.*;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;

public class MenuPrincipal extends JFrame {
    private JPanel pnlSalida;
    private JPanel pnlEncabezado;
    private JButton btnMenu;
    private JLabel lblusuario;
    private JLabel lblRol;
    private JPanel pnlmenu;
    private JButton btnRSalidas;
    private JButton btnDInventario;
    private JButton btnEstadisticas;
    private JButton btnRUsuario;
    private JButton btncerrarSesión;
    private JPanel pnlDatos;
    private JButton btnMenuRSalidas;
    private JButton btnMenuInforme;
    private JButton btnMenuREntradas;
    private JButton btnMenuDetallesI;
    private JPanel pnlMenuP;
    private JButton btnMenuRegistroU;
    private JButton btnREntradas;
    private JButton btnInicio;

    private GestionSesion sesionActual;
    private EmpleadoControlador controlador;

    public MenuPrincipal(){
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
        btnMenuInforme.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {
                accederInformeEsta();
            }
        });
        btnMenuREntradas.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {
                accederREntradas();
            }
        });
        btnMenuDetallesI.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {
                accederDetallesI();
            }
        });
        btnMenuRegistroU.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {
                accederRegistroU();
            }
        });

        //Menu botones listeners
        btnInicio.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {
                accederInicio();
            }
        });
        btnDInventario.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {
                accederDetallesI();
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
    }

    private void initVista(){
        this.setContentPane(pnlMenuP);
        this.setExtendedState(JFrame.MAXIMIZED_BOTH);
        this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        this.setTitle("Menu principal");

        pnlmenu.setVisible(false);

        String nivelPrivilegio = sesionActual.getEmpleadoActual().getCargo();

        lblusuario.setText(sesionActual.getEmpleadoActual().getNombre());
        lblRol.setText(nivelPrivilegio);

        switch (nivelPrivilegio){
            case "vendedor":
                btnRUsuario.setVisible(false);
                btnMenuRegistroU.setVisible(false);
                break;
            case "almacenista" :
                btnRUsuario.setVisible(false);
                btnMenuRegistroU.setVisible(false);
                break;
        }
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

    private void accederREntradas(){
        new RegistroMovimientos().setVisible(true);
        this.dispose();
    }

    private void accederDetallesI(){
        new DetallesInventario().setVisible(true);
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
