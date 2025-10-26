package org.catedra.Vistas.forms;

import org.catedra.Controladores.EmpleadoControlador;
import org.catedra.Controladores.ProductosControlador;
import org.catedra.Modelos.Producto;
import org.catedra.utils.GestionSesion;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.util.List;

public class Notificaciones extends JFrame {
    private JPanel pnlEntrada;
    private JPanel pnlEncabezado;
    private JButton btnMenu;
    private JLabel lblUsuario;
    private JLabel lblRol;
    private JPanel pnlDatos;
    private JTable tblNotis;
    private JLabel lblTitulo;
    private JPanel pnlmenu;
    private JButton btnRSalidas;
    private JButton btnREntradas;
    private JButton btnDInventario;
    private JButton btnEstadisticas;
    private JButton btnRUsuario;
    private JButton btncerrarSesión;
    private JButton btnInicio;
    private JPanel pnlNotificaciones;
    private JScrollPane pnlAlertasDatos;

    private GestionSesion sesionActual;
    private EmpleadoControlador controlador;
    private ProductosControlador controladorProd;

    private List<Producto> productosAlerta;

    public Notificaciones(){
        sesionActual = GestionSesion.getInstancia();
        controlador = new EmpleadoControlador();
        controladorProd = new ProductosControlador();

        productosAlerta = controladorProd.alertaExistencia();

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
        this.setContentPane(pnlNotificaciones);
        this.setExtendedState(JFrame.MAXIMIZED_BOTH);
        this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        this.setTitle("Registro salida");

        pnlmenu.setVisible(false);

        String nivelPrivilegio = sesionActual.getEmpleadoActual().getCargo();

        lblUsuario.setText(sesionActual.getEmpleadoActual().getNombre());
        lblRol.setText(nivelPrivilegio);

        if(productosAlerta.isEmpty()){
            lblTitulo.setText("Todo correcto. Ningun producto esta en niveles críticos de existencia");
            pnlAlertasDatos.setVisible(false);
        }

        cargarDatosTabla();

        switch (nivelPrivilegio){
            case "vendedor":
                btnRUsuario.setVisible(false);
                break;
            case "almacenista" :
                btnRUsuario.setVisible(false);
                break;
        }
    }

    private void cargarDatosTabla(){
        String[] columnas = {
                "ID",
                "Nombre",
                "Cantidad actual",
                "Cantidad minima",
        };
        DefaultTableModel modelo = new DefaultTableModel(columnas, 0);

        for(Producto p : productosAlerta){
            Object[] fila = {
                    p.getId(),
                    p.getNombre(),
                    String.format("%d", p.getCantidad()),
                    String.format("%d", p.getCantidadMinima()),
            };
            modelo.addRow(fila);
        }
        tblNotis.setModel(modelo);
    }

    //Acciones para botones de menu
    private void accederInicio(){
        new MenuPrincipal().setVisible(true);
        this.dispose();
    }

    private void acederREntradas(){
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

    private void accederRSalidas(){
        new RegistroMovimientos().setVisible(true);
        this.dispose();
    }
}
