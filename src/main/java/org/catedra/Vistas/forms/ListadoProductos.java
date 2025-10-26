package org.catedra.Vistas.forms;

import net.sf.jasperreports.engine.JRException;
import net.sf.jasperreports.engine.JasperFillManager;
import net.sf.jasperreports.engine.JasperPrint;
import net.sf.jasperreports.engine.JasperReport;
import net.sf.jasperreports.engine.util.JRLoader;
import net.sf.jasperreports.view.JasperViewer;
import org.catedra.Controladores.*;
import org.catedra.Modelos.Producto;
import org.catedra.utils.DBUtil;
import org.catedra.utils.GestionSesion;

import javax.swing.*;
import javax.swing.event.ListSelectionEvent;
import javax.swing.event.ListSelectionListener;
import javax.swing.table.DefaultTableModel;
import java.awt.event.*;
import java.util.*;

public class ListadoProductos extends JFrame{
    private JPanel pnlEntrada;
    private JPanel pnlEncabezado;
    private JButton btnMenu;
    private JLabel lblUsuario;
    private JLabel lblRol;
    private JPanel pnlDatos;
    private JTable tblProductos;
    private JButton btnEditar;
    private JButton btnEliminar;
    private JButton button3;
    private JComboBox cmbCategoria;
    private JComboBox cmbMarca;
    private JTextField txtBuscarProd;
    private JButton btnBuscarProd;
    private JPanel pnlmenu;
    private JButton btnRSalidas;
    private JButton btnREntradas;
    private JButton btnDInventario;
    private JButton btnEstadisticas;
    private JButton btnRUsuario;
    private JButton btncerrarSesión;
    private JButton btnInicio;
    private JPanel pnlListadoProd;
    private JScrollPane pnlProductos;
    private JButton btnLimpiarFiltros;
    private JPanel pnlAcciones;

    private GestionSesion sesionActual;
    private EmpleadoControlador controladorEmp;
    private ProductosControlador controladorProd;

    List<Producto> productos = new ArrayList<>();

    public ListadoProductos(){
        sesionActual = GestionSesion.getInstancia();
        controladorEmp = new EmpleadoControlador();
        controladorProd = new ProductosControlador();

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
        cmbMarca.addItemListener(new ItemListener() {
            @Override
            public void itemStateChanged(ItemEvent e) {
                if(e.getStateChange() == ItemEvent.SELECTED){
                    buscarProductoMarca();
                }
            }
        });
        cmbCategoria.addItemListener(new ItemListener() {
            @Override
            public void itemStateChanged(ItemEvent e) {
                if(e.getStateChange() == ItemEvent.SELECTED){
                    buscarProductoCategoria();
                }
            }
        });
        btnBuscarProd.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {
                buscarProducto();
            }
        });
        btnLimpiarFiltros.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {
                productos = controladorProd.listarProductos();
                cargarDatosTabla();
                //deja vacio el campo de categoria
                cmbCategoria.setSelectedIndex(-1);
                //deja vacio el campo de marca
                cmbMarca.setSelectedIndex(-1);
                //deja vacio el campo de busqueda por id de producto
            }
        });
        btnEditar.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {
                editarProducto();
            }
        });
        btnEliminar.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {
                eliminarProducto();

            }
        });
        button3.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {
                verReporte();
            }
        });
    }

    private void initVista(){
        this.setContentPane(pnlListadoProd);
        this.setExtendedState(JFrame.MAXIMIZED_BOTH);
        this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        this.setTitle("Listado de productos");

        pnlmenu.setVisible(false);

        productos = controladorProd.listarProductos();
        cargarDatosTabla();

        String nivelPrivilegio = sesionActual.getEmpleadoActual().getCargo();

        lblUsuario.setText(sesionActual.getEmpleadoActual().getNombre());
        lblRol.setText(nivelPrivilegio);

        switch (nivelPrivilegio){
            case "vendedor":
                btnRUsuario.setVisible(false);
                btnEliminar.setVisible(false);
                btnEditar.setVisible(false);
                break;
            case "almacenista" :
                btnRUsuario.setVisible(false);
                break;
        }
    }

    private void editarProducto(){
        btnEditar.setEnabled(false);
        btnEliminar.setEnabled(false);
        ListSelectionListener listener = new ListSelectionListener() {
            @Override
            public void valueChanged(ListSelectionEvent e) {
                if(!e.getValueIsAdjusting()){
                    int filaIndex = tblProductos.getSelectedRow();
                    if(filaIndex != -1){
                        String idProducto = tblProductos.getValueAt(filaIndex, 0).toString();

                        accederEditarProd(idProducto);
                        tblProductos.getSelectionModel().removeListSelectionListener(this);

                        btnEditar.setEnabled(true);
                        btnEliminar.setEnabled(true);
                    }
                }
            }
        };

        tblProductos.getSelectionModel().addListSelectionListener(listener);
    }

    private void eliminarProducto(){
        btnEditar.setEnabled(false);
        btnEliminar.setEnabled(false);
        ListSelectionListener listener = new ListSelectionListener() {
            @Override
            public void valueChanged(ListSelectionEvent e) {
                if(!e.getValueIsAdjusting()){
                    int filaIndex = tblProductos.getSelectedRow();
                    if(filaIndex != -1){
                        String idProducto = tblProductos.getValueAt(filaIndex, 0).toString();
                        String nombreProd = tblProductos.getValueAt(filaIndex, 1).toString();

                        int op = JOptionPane.showConfirmDialog(null, "¿Desea eliminar el producto : " + nombreProd + "?",
                                "Eliminar producto", JOptionPane.YES_NO_OPTION);

                        if(op == JOptionPane.YES_OPTION){
                            controladorProd.eliminarProducto(idProducto);
                        }

                        productos = controladorProd.listarProductos();
                        cargarDatosTabla();

                        tblProductos.getSelectionModel().removeListSelectionListener(this);

                        btnEditar.setEnabled(true);
                        btnEliminar.setEnabled(true);
                    }
                }
            }
        };

        tblProductos.getSelectionModel().addListSelectionListener(listener);
    }

    private void cargarDatosTabla(){
        String[] columnas = {
                "ID",
                "Nombre",
                "Categoria",
                "Proveedor",
                "Marca",
                "Precio unitario",
                "Precio venta",
                "Cantidad",
                "Cantidad minima",
                "Valor total"
        };
        DefaultTableModel modelo = new DefaultTableModel(columnas, 0);

        for(Producto p : productos){
            Object[] fila = {
                    p.getId(),
                    p.getNombre(),
                    p.getCategoria(),
                    p.getProveedor(),
                    p.getMarca(),
                    String.format("$%.2f",p.getPrecioUnitario()),
                    String.format("$%.2f",p.getPrecioVenta()),
                    String.format("%d", p.getCantidad()),
                    String.format("%d", p.getCantidadMinima()),
                    String.format("$%.2f",p.getValorTotal()),
            };
            modelo.addRow(fila);
        }
        tblProductos.setModel(modelo);
    }

    private void buscarProductoMarca(){
        String nombreMarca = cmbMarca.getSelectedItem().toString();
        productos = controladorProd.listarProductosMarca(nombreMarca);

        if(productos.isEmpty()){
            informes("El producto que esta buscando no existe");
            return;
        }
        cargarDatosTabla();
        //deja vacio el campo de categoria
        cmbCategoria.setSelectedIndex(-1);
        //deja vacio el campo de busqueda por id de producto
    }

    private void buscarProductoCategoria(){
        String nombreCategoria = cmbCategoria.getSelectedItem().toString();
        productos = controladorProd.listarProductosCategoria(nombreCategoria);

        if(productos.isEmpty()){
            informes("El producto que esta buscando no existe");
            return;
        }
        cargarDatosTabla();

        //deja vacio el campo de marca
        cmbMarca.setSelectedIndex(-1);
        //deja vacio el campo de busqueda por id de producto
    }

    private void buscarProducto(){
        String idProducto = txtBuscarProd.getText().trim();
        productos.clear();

        Producto producto = controladorProd.obtenerProducto(idProducto.toUpperCase());

        if(producto == null){
            informes("El producto que esta buscando no existe");
            return;
        }

        productos.add(producto);

        cargarDatosTabla();
        //deja vacio el campo de categoria
        cmbCategoria.setSelectedIndex(-1);
        //deja vacio el campo de marca
        cmbMarca.setSelectedIndex(-1);
    }

    private void accederEditarProd(String idProducto){
        new EditarProducto(idProducto).setVisible(true);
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

    private void verReporte(){
        String path = "src/main/resources/Reports/listadoProductos.jasper";
        JasperReport jr = null;
        try{
            jr = (JasperReport) JRLoader.loadObjectFromFile(path);
            JasperPrint jp = JasperFillManager.fillReport(jr, null, DBUtil.getConexion());
            JasperViewer jv = new JasperViewer(jp, false);
            jv.setVisible(true);

        } catch (JRException ex){
            System.out.println(ex);
        }
    }

    public void alertas(String texto){
        JOptionPane.showConfirmDialog(null, texto,
                "Registro de empleado", JOptionPane.OK_OPTION, JOptionPane.ERROR_MESSAGE);
    }

    public void informes(String texto){
        JOptionPane.showConfirmDialog(null, texto,
                "Registro de empleado", JOptionPane.OK_OPTION, JOptionPane.INFORMATION_MESSAGE);
    }
}
