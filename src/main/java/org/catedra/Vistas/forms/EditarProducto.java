package org.catedra.Vistas.forms;

import org.catedra.Controladores.ProductosControlador;
import org.catedra.Modelos.Producto;

import javax.swing.*;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.util.*;

public class EditarProducto extends JFrame{
    private JTextField txtNomreProd;
    private JComboBox cmbMarca;
    private JSpinner numPrecioV;
    private JSpinner numPrecioU;
    private JSpinner numCantidadM;
    private JSpinner numCantidad;
    private JComboBox cmbProveedor;
    private JComboBox cmbCategoria;
    private JButton guardarCambiosButton;
    private JButton cancelarButton;
    private JPanel pnlEditarPRod;
    private JLabel lblIdProducto;

    ProductosControlador controladorProd;

    private String idProducto;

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


    public EditarProducto(String idProducto){
        controladorProd = new ProductosControlador();

        this.idProducto = idProducto;

        initVista();
        guardarCambiosButton.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {
                guardarCambios();
            }
        });
        guardarCambiosButton.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {
                guardarCambios();
            }
        });
        cancelarButton.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {
                regresarListado();
            }
        });
    }

    private void initVista(){
        this.setContentPane(pnlEditarPRod);
        this.setExtendedState(JFrame.MAXIMIZED_BOTH);
        this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        this.setTitle("Editar producto");


        SpinnerNumberModel modeloPrecioU = new SpinnerNumberModel(0.0, 0.0, null, 0.5);
        numPrecioU.setModel(modeloPrecioU);
        SpinnerNumberModel modeloPrecioV = new SpinnerNumberModel(0.0, 0.0, null, 0.5);
        numPrecioV.setModel(modeloPrecioV);
        CargarDatosProducto();
    }

    private void guardarCambios(){
        Producto producto = new Producto();

        producto.setId(idProducto);
        producto.setNombre(txtNomreProd.getText());
        producto.setPrecioUnitario(Double.parseDouble(numPrecioU.getValue().toString()));
        producto.setPrecioVenta(Double.parseDouble(numPrecioV.getValue().toString()));
        producto.setCantidadMinima(Integer.parseInt(numCantidadM.getValue().toString()));

        producto.setIdCategoria(categorias.get(cmbCategoria.getSelectedItem()));
        producto.setIdMarca((marcas.get(cmbMarca.getSelectedItem())));
        producto.setIdProveedor(proveedores.get(cmbProveedor.getSelectedItem()));

        System.out.println(proveedores.get(cmbProveedor.getSelectedItem().toString()));
        producto.setCategoria(cmbCategoria.getSelectedItem().toString());
        producto.setMarca(cmbMarca.getSelectedItem().toString());
        producto.setProveedor(cmbProveedor.getSelectedItem().toString());

        if(producto.getId().isBlank() || producto.getNombre().isBlank() || producto.getPrecioUnitario() == 0 || producto.getPrecioVenta() == 0 || producto.getCantidadMinima() == 0){
            alertas("Campos requeridos vacios");
            return;
        }

        if(producto.getPrecioVenta() < 0 || producto.getPrecioUnitario() < 0 || producto.getCantidad() < 0 || producto.getCantidadMinima() < 0){
            alertas("Los campos numéricos no pueden contener valores negativos");
            return;
        }

        if(producto.getPrecioUnitario() > producto.getPrecioVenta()){
            informes("El precio unitario no puede ser mayor al precio de venta");
            return;
        }

        boolean editado = controladorProd.editarProductos(producto);

        if(!editado){
            alertas("Problemas al momento de guardar los datos del producto");
            return;
        }

        informes("Datos guardados exitosamente");
        regresarListado();
    }

    private void CargarDatosProducto(){
        Producto producto = new Producto();
        producto = controladorProd.obtenerProducto(idProducto);

        lblIdProducto.setText(producto.getId());
        txtNomreProd.setText(producto.getNombre());
        numPrecioU.setValue(producto.getPrecioUnitario());
        numPrecioV.setValue(producto.getPrecioVenta());
        numCantidadM.setValue(producto.getCantidadMinima());
    }

    private void regresarListado(){
        new ListadoProductos().setVisible(true);
        this.dispose();
    }

    public void alertas(String texto){
        JOptionPane.showConfirmDialog(null, texto,
                "Edicion de producto", JOptionPane.OK_OPTION, JOptionPane.ERROR_MESSAGE);
    }

    public void informes(String texto){
        JOptionPane.showConfirmDialog(null, texto,
                "Edicion de producto", JOptionPane.OK_OPTION, JOptionPane.INFORMATION_MESSAGE);
    }
}
