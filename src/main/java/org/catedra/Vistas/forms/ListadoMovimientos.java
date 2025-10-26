package org.catedra.Vistas.forms;

import org.catedra.Controladores.EmpleadoControlador;
import org.catedra.Controladores.MovimientoControlador;
import org.catedra.Modelos.MovimientoInventario;
import org.catedra.utils.GestionSesion;

import javax.swing.*;
import javax.swing.event.ListSelectionEvent;
import javax.swing.event.ListSelectionListener;
import javax.swing.table.DefaultTableModel;
import java.awt.event.ItemEvent;
import java.awt.event.ItemListener;
import java.util.*;
import java.awt.Dimension;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;

public class ListadoMovimientos extends JFrame{
    private JPanel pnlEntrada;
    private JButton btnMenu;
    private JPanel pnlmenu;
    private JPanel pnlEntradaContenedor;
    private JPanel pnlEncabezado;
    private JButton btnRSalidas;
    private JButton btnREntradas;
    private JButton btnDInventario;
    private JButton btnEstadisticas;
    private JPanel pnlDatos;
    private JTable tblMovimientos;
    private JTextField txtBusqueda;
    private JButton btnBuscar;
    private JButton btnRUsuario;
    private JButton btncerrarSesión;
    private JLabel lblRol;
    private JLabel lblUsuario;
    private JButton btnInicio;
    private JComboBox cmbTipo;
    private JComboBox cmbCategoria;
    private JButton btnDetalles;
    private JScrollPane movimientoScroll;
    private JButton btnLimpiarFiltros;

    private GestionSesion sesionActual;
    private EmpleadoControlador controladorEmp;
    private MovimientoControlador controladorMov;

    private List<MovimientoInventario> movimientosInv = new ArrayList<>();

    public ListadoMovimientos() {
        sesionActual = GestionSesion.getInstancia();
        controladorEmp = new EmpleadoControlador();
        controladorMov = new MovimientoControlador();

        this.setContentPane(pnlEntrada);
        this.setExtendedState(JFrame.MAXIMIZED_BOTH);
        this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        this.setType(Type.UTILITY);
        this.setTitle("Registrar entrada");
        this.setMinimumSize(new Dimension(JFrame.MAXIMIZED_BOTH,JFrame.MAXIMIZED_BOTH));

        initVista();

        pnlmenu.setVisible(false);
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

        cmbCategoria.addItemListener(new ItemListener() {
            @Override
            public void itemStateChanged(ItemEvent e) {
                buscarMovimientoCateg();
            }
        });

        cmbTipo.addItemListener(new ItemListener() {
            @Override
            public void itemStateChanged(ItemEvent e) {
                buscarMovimientoTip();
            }
        });
        btnBuscar.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {
                buscarMovimiento();
            }
        });
        btnDetalles.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {
                verMovimientoDetalles();
            }
        });
        btnLimpiarFiltros.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {
                movimientosInv = controladorMov.listarMovimientos();
                cargarDatosTabla();
                cmbCategoria.setSelectedIndex(-1);
                cmbTipo.setSelectedIndex(-1);
            }
        });
    }

    private void initVista(){
        this.setContentPane(pnlEntrada);
        this.setExtendedState(JFrame.MAXIMIZED_BOTH);
        this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        this.setTitle("Listado de movimientos");

        pnlmenu.setVisible(false);

        String nivelPrivilegio = sesionActual.getEmpleadoActual().getCargo();

        movimientosInv = controladorMov.listarMovimientos();
        cargarDatosTabla();

        lblUsuario.setText(sesionActual.getEmpleadoActual().getNombre());
        lblRol.setText(nivelPrivilegio);

        switch (nivelPrivilegio){
            case "vendedor":
                btnRUsuario.setVisible(false);
                btnRSalidas.setVisible(false);
                break;
            case "almacenista" :
                btnRUsuario.setVisible(false);
                break;
        }
    }

    private void cargarDatosTabla(){
        String[] columnas = {
                "ID",
                "IDEmpleado",
                "Nombre empleado",
                "Categoria movimiento",
                "Tipo movimiento",
                "Fecha"
        };
        DefaultTableModel modelo = new DefaultTableModel(columnas, 0);

        for(MovimientoInventario m : movimientosInv){
            Object[] fila = {
                    m.getId(),
                    m.getIdEmpleado(),
                    m.getNombreEmpleado(),
                    m.getCategoriaMov(),
                    m.getTipoMov(),
                    m.getFechaMovimiento()
            };
            modelo.addRow(fila);
        }
        tblMovimientos.setModel(modelo);
    }

    private void buscarMovimientoCateg(){
        String nombreCategoria = cmbCategoria.getSelectedItem().toString();
        movimientosInv = controladorMov.obtenerMovimientoCategoria(nombreCategoria);

        cargarDatosTabla();
        cmbTipo.setSelectedIndex(-1);
    }

    private void buscarMovimiento(){
        String IDEmpleado = txtBusqueda.getText().trim();

        movimientosInv = controladorMov.obtenerMovimientosInventarioEmp(IDEmpleado);

        cargarDatosTabla();

        cmbCategoria.setSelectedIndex(-1);
        cmbTipo.setSelectedIndex(-1);
    }

    private void verMovimientoDetalles(){
        btnDetalles.setEnabled(false);
        ListSelectionListener listener = new ListSelectionListener() {
            @Override
            public void valueChanged(ListSelectionEvent e) {
                if(!e.getValueIsAdjusting()){
                    int filaIndex = tblMovimientos.getSelectedRow();
                    if(filaIndex != -1){
                        int idMovimiento = Integer.parseInt(tblMovimientos.getValueAt(filaIndex, 0).toString());

                        int op = JOptionPane.showConfirmDialog(null, "¿Desea ver los detalles del movimiento seleccionado?",
                                "Ver detalles", JOptionPane.YES_NO_OPTION);

                        if(op == JOptionPane.YES_OPTION){
                            accederDetallesMovimiento(idMovimiento);
                        }

                        cargarDatosTabla();

                        tblMovimientos.getSelectionModel().removeListSelectionListener(this);

                        btnDetalles.setEnabled(true);
                    }
                }
            }
        };

        tblMovimientos.getSelectionModel().addListSelectionListener(listener);
    }

    private void buscarMovimientoTip(){
        String nombreTipo = cmbTipo.getSelectedItem().toString();
        movimientosInv = controladorMov.obtenerMovimientoTipo(nombreTipo);

        cargarDatosTabla();
        cmbCategoria.setSelectedIndex(-1);
    }

    private void accederDetallesMovimiento(int idMov){
        new DetallesMovimiento(idMov).setVisible(true);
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
        controladorEmp.cerrarSesion();
    }
}
