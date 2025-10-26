package org.catedra.Vistas.forms;

import org.catedra.Controladores.EmpleadoControlador;
import org.catedra.Controladores.ProductosControlador;
import org.catedra.utils.GestionSesion;

import javax.swing.*;
import javax.swing.event.ListSelectionEvent;
import javax.swing.event.ListSelectionListener;
import javax.swing.table.DefaultTableModel;
import java.awt.event.*;
import java.util.*;

import org.catedra.Modelos.Producto;

public class RegistroProducto extends JFrame{
    private JPanel pnlRProductos;
    private JPanel pnlSalida;
    private JPanel pnlEncabezado;
    private JButton btnMenu;
    private JLabel lblRol;
    private JPanel pnlmenu;
    private JPanel pnlDatos;
    private JTextField txtNomreProd;
    private JTextField txtCodigoProd;
    private JComboBox cmbMarca;
    private JButton btnFinalizarR;
    private JButton btnLimpiarRegistro;
    private JButton btnCancelarR;
    private JButton btnEditarInfo;
    private JTable tblProductos;
    private JButton btnRProducto;
    private JLabel lblUsuario;
    private JButton btnRSalidas;
    private JButton btnREntradas;
    private JButton btnDInventario;
    private JButton btnEstadisticas;
    private JButton btnRUsuario;
    private JButton btncerrarSesión;
    private JButton btnInicio;
    private JSpinner numPrecioV;
    private JSpinner numPrecioU;
    private JSpinner numCantidadM;
    private JSpinner numCantidad;
    private JComboBox cmbCategoria;
    private JComboBox cmbProveedor;

    private GestionSesion sesionActual;
    private EmpleadoControlador controladorEmp;
    private ProductosControlador controladorProd;

    private HashMap<String, Integer> marcas = new HashMap<String, Integer>() {{
        put("BIC", 1);
        put("Pilot", 2);
        put("Stabilo", 3);
        put("Faber-Castell", 4);
        put("Papermate", 5);
        put("Sharpie", 6);
        put("Staedtler", 7);
        put("Pentel", 8);
        put("Uni-ball", 9);
        put("Artesco", 10);
    }};

    private HashMap<String, Integer> proveedores = new HashMap<String, Integer>(){{
        put("Distribuidora Central", 1);
        put("Papelería Mayorista", 2);
        put("Importadora Global", 3);
    }};

    private HashMap<String, Integer> categorias = new HashMap<String, Integer>(){{
        put("Escritura", 1);
        put("Cuadernos", 2);
        put("Oficina", 3);
        put("Arte", 4);
        put("Escolares", 5);
    }};

    private List<Producto> productosRegistrar = new ArrayList<>();

    public RegistroProducto(){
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
        btnRProducto.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {
                registrarProductos();
            }
        });
        btnFinalizarR.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {
                finalizarProceso();
            }
        });
        btnLimpiarRegistro.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {
                productosRegistrar.clear();
                cargarProductosTabla();
            }
        });
        btnCancelarR.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {
                accederInicio();
            }
        });
        btnEditarInfo.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {
                editarProducto();
            }
        });
    }

    private void initVista(){
        this.setContentPane(pnlRProductos);
        this.setExtendedState(JFrame.MAXIMIZED_BOTH);
        this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        this.setTitle("Registro producto");

        pnlmenu.setVisible(false);

        SpinnerNumberModel modeloPrecioU = new SpinnerNumberModel(1.5, 0.0, null, 0.5);
        numPrecioU.setModel(modeloPrecioU);
        SpinnerNumberModel modeloPrecioV = new SpinnerNumberModel(1.5, 0.0, null, 0.5);
        numPrecioV.setModel(modeloPrecioV);

        String nivelPrivilegio = sesionActual.getEmpleadoActual().getCargo();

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

    private void cargarProductosTabla(){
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

        for(Producto p : productosRegistrar){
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
        modelo.isCellEditable(0,0);
        tblProductos.setModel(modelo);
    }

    private void registrarProductos(){
        Producto producto = new Producto();

        producto.setId(txtCodigoProd.getText().trim());
        producto.setNombre(txtNomreProd.getText().trim());
        producto.setPrecioUnitario(Double.parseDouble(numPrecioU.getValue().toString()));
        producto.setPrecioVenta(Double.parseDouble(numPrecioV.getValue().toString()));
        producto.setCantidad(Integer.parseInt(numCantidad.getValue().toString()));
        producto.setCantidadMinima(Integer.parseInt(numCantidadM.getValue().toString()));

        producto.setIdCategoria(categorias.get(cmbCategoria.getSelectedItem().toString()));
        producto.setIdMarca(marcas.get(cmbMarca.getSelectedItem().toString()));
        producto.setIdProveedor(proveedores.get(cmbProveedor.getSelectedItem().toString()));

        producto.setCategoria(cmbCategoria.getSelectedItem().toString());
        producto.setMarca(cmbMarca.getSelectedItem().toString());
        producto.setProveedor(cmbProveedor.getSelectedItem().toString());

        if(producto.getId().isBlank() || producto.getNombre().isBlank() || producto.getPrecioUnitario() == 0 || producto.getPrecioVenta() == 0 || producto.getCantidad() == 0 || producto.getCantidadMinima() == 0){
            alertas("Campos requeridos vacios");
            return;
        }

        if(producto.getId().length() > 8){
            alertas("El id del producto no puede ser mayor a ocho caracteres");
        }

        if(producto.getPrecioVenta() < 0 || producto.getPrecioUnitario() < 0 || producto.getCantidad() < 0 || producto.getCantidadMinima() < 0){
            alertas("Los campos numéricos no pueden contener valores negativos");
        }

        if(producto.getCantidad() < producto.getCantidadMinima()){
            informes("La cantidad inicial no puede ser inferior a la cantidad minima");
            return;
        }

        if(producto.getPrecioUnitario() > producto.getPrecioVenta()){
            informes("El precio unitario no puede ser mayor al precio de venta");
            return;
        }

        productosRegistrar.add(producto);

        cargarProductosTabla();
    }


    private void editarProducto(){
        ListSelectionListener listener = new ListSelectionListener() {
            @Override
            public void valueChanged(ListSelectionEvent e) {
                if(!e.getValueIsAdjusting()){
                    int filaIndex = tblProductos.getSelectedRow();
                    if(filaIndex != -1){
                        String idPRoducto = tblProductos.getValueAt(filaIndex, 0).toString();

                        for(Producto p : productosRegistrar){
                            if(idPRoducto.equals(p.getId())){
                                txtCodigoProd.setText(p.getId());
                                txtNomreProd.setText(p.getNombre());
                                cmbCategoria.setSelectedIndex(-1);
                                cmbMarca.setSelectedIndex(-1);
                                numCantidad.setValue(p.getCantidad());
                                numCantidadM.setValue(p.getCantidadMinima());
                                numPrecioU.setValue(p.getPrecioUnitario());
                                numPrecioV.setValue(p.getPrecioVenta());

                                int indexPEditar = productosRegistrar.indexOf(p);
                                productosRegistrar.remove(indexPEditar);
                                cargarProductosTabla();
                                tblProductos.getSelectionModel().removeListSelectionListener(this);
                            }
                        }
                    }
                }
            }
         };

        tblProductos.getSelectionModel().addListSelectionListener(listener);
    }

    private void finalizarProceso(){
        boolean registrados = controladorProd.registrarProductos(productosRegistrar);

        if(!registrados){
            informes("Problemas al momento de registrar los productos");
            return;
        }

        informes("Productos registrados exitosamente");
        new MenuPrincipal().setVisible(true);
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

    public void alertas(String texto){
        JOptionPane.showConfirmDialog(null, texto,
                "Registro de producto", JOptionPane.OK_OPTION, JOptionPane.ERROR_MESSAGE);
    }

    public void informes(String texto){
        JOptionPane.showConfirmDialog(null, texto,
                "Registro de producto", JOptionPane.OK_OPTION, JOptionPane.INFORMATION_MESSAGE);
    }
}
