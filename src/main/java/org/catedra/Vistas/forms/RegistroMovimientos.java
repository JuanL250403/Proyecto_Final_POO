package org.catedra.Vistas.forms;

import net.sf.jasperreports.engine.JRException;
import net.sf.jasperreports.engine.JasperFillManager;
import net.sf.jasperreports.engine.JasperPrint;
import net.sf.jasperreports.engine.JasperReport;
import net.sf.jasperreports.engine.util.JRLoader;
import net.sf.jasperreports.view.JasperViewer;
import org.catedra.Controladores.EmpleadoControlador;
import org.catedra.Controladores.MovimientoControlador;
import org.catedra.Controladores.ProductosControlador;
import org.catedra.Modelos.MovimientoInventario;
import org.catedra.Modelos.Producto;
import org.catedra.Modelos.MovimientoDetalle;
import org.catedra.utils.DBUtil;
import org.catedra.utils.GestionSesion;

import javax.swing.*;
import javax.swing.event.ListSelectionEvent;
import javax.swing.event.ListSelectionListener;
import javax.swing.table.DefaultTableModel;
import java.awt.event.ItemEvent;
import java.awt.event.ItemListener;
import java.util.*;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;

public class RegistroMovimientos extends JFrame {
    private JPanel pnlEntrada;
    private JPanel pnlEncabezado;
    private JButton btnMenu;
    private JLabel lblRol;
    private JPanel pnlmenu;
    private JButton btnRSalidas;
    private JButton btnRUsuario;
    private JPanel pnlDatos;
    private JTextField txtCodigoProd;
    private JSpinner txtCantidad;
    private JButton btnRegistrarP;
    private JButton btnFinalizarR;
    private JButton btnCancelarR;
    private JTable tblProductos;
    private JButton btnEditarInfo;
    private JLabel lblSubTotal;
    private JLabel lblPorcentajeIVA;
    private JLabel lblValorTotal;
    private JLabel lblUsuario;
    private JComboBox cmbEntrada;
    private JPanel pnlRegistroE;
    private JButton btnREntradas;
    private JButton btnDInventario;
    private JButton btnEstadisticas;
    private JButton btncerrarSesión;
    private JButton btnInicio;
    private JComboBox cmbSalida;
    private JLabel lblMontoIVA;

    private GestionSesion sesionActual;
    private EmpleadoControlador controlador;
    private ProductosControlador controladorProd;
    private MovimientoControlador conntroladorMov;

    private double porcentajeIVA = 0;
    private boolean esSalidaInventario = false;

    private MovimientoInventario movimientoInventario = new MovimientoInventario();

    private List<Producto> productosRegistrar = new ArrayList<>();

    private List<MovimientoDetalle> registrosMovimiento = new ArrayList<>();

    private HashMap<String, Integer> entradas = new HashMap<String, Integer>() {{
        put("Compra a vendedor", 1);
        put("Devolución de cliente", 2);
        put("Donación", 3);
        put("Transferencia recibida", 4);
    }};

    private HashMap<Integer, Double> entradasIVA = new HashMap<Integer, Double>() {{
        put(1, 13.0);
        put(2, 0.0);
        put(3, 0.0);
        put(4, 0.0);
    }};

    private HashMap<String, Integer> salidas = new HashMap<String, Integer>() {{
        put("Transferencia enviada", 5);
        put("Venta", 6);
        put("Devolución a proveedor", 7);
        put("Merma o deterioro", 8);
        put("Consumo interno", 9);
    }};

    private HashMap<Integer, Double> salidasIVA = new HashMap<Integer, Double>() {{
        put(5, 0.0);
        put(6, 13.0);
        put(7, 0.0);
        put(8, 0.0);
        put(9, 13.0);
    }};

    public RegistroMovimientos(){
        controladorProd = new ProductosControlador();
        sesionActual = GestionSesion.getInstancia();
        controlador = new EmpleadoControlador();
        conntroladorMov = new MovimientoControlador();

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

        btnRegistrarP.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {
                registrarProd();
            }
        });
        cmbEntrada.addItemListener(new ItemListener() {
            @Override
            public void itemStateChanged(ItemEvent e) {
                datosEntrada();
            }
        });
        cmbSalida.addItemListener(new ItemListener() {
            @Override
            public void itemStateChanged(ItemEvent e) {
                datosSalida();
            }
        });
        btnFinalizarR.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {
                registrarMovimiento();

                String path = "src/main/resources/Reports/movimiento.jasper";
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
        });
        cmbSalida.addItemListener(new ItemListener() {
            @Override
            public void itemStateChanged(ItemEvent e) {
                if(e.getStateChange() == ItemEvent.SELECTED){
                    movimientoComoSalida();
                }
            }
        });
        cmbEntrada.addItemListener(new ItemListener() {
            @Override
            public void itemStateChanged(ItemEvent e) {
                if(e.getStateChange() == ItemEvent.SELECTED){
                    movimientoComoEntrada();
                }
            }
        });
        btnCancelarR.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {
                regresar();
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
        this.setContentPane(pnlRegistroE);
        this.setExtendedState(JFrame.MAXIMIZED_BOTH);
        this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        this.setTitle("Registro de movimiento");

        pnlmenu.setVisible(false);

        String nivelPrivilegio = sesionActual.getEmpleadoActual().getCargo();

        lblUsuario.setText(sesionActual.getEmpleadoActual().getNombre());
        lblRol.setText(nivelPrivilegio);

        switch (nivelPrivilegio){
            case "vendedor":
                btnRUsuario.setVisible(false);

                cmbEntrada.addItem("Devolución de cliente");
                cmbSalida.addItem("Venta");
                break;
            case "almacenista":
                btnRUsuario.setVisible(false);

                cmbEntrada.addItem("Compra a vendedor");
                cmbEntrada.addItem("Devolución de cliente");
                cmbEntrada.addItem("Donación");
                cmbEntrada.addItem("Transferencia recibida");

                cmbSalida.addItem("Transferencia enviada");
                cmbSalida.addItem("Venta");
                cmbSalida.addItem("Devolución a proveedor");
                cmbSalida.addItem("Merma o deterioro");
                cmbSalida.addItem("Consumo interno");
                break;
            case "administrador":

                cmbEntrada.addItem("Compra a vendedor");
                cmbEntrada.addItem("Devolución de cliente");
                cmbEntrada.addItem("Donación");
                cmbEntrada.addItem("Transferencia recibida");

                cmbSalida.addItem("Transferencia enviada");
                cmbSalida.addItem("Venta");
                cmbSalida.addItem("Devolución a proveedor");
                cmbSalida.addItem("Merma o deterioro");
                cmbSalida.addItem("Consumo interno");

                break;
        }

        cmbSalida.setSelectedIndex(-1);
        cmbEntrada.setSelectedIndex(-1);
    }

    private void registrarProd(){
        String idProducto = txtCodigoProd.getText();

        Producto producto = controladorProd.obtenerProducto(idProducto);

        if(producto == null){
            informes("EL producto no se ecuentra en el inventario");
            return;
        }

        if(cmbEntrada.getSelectedIndex() == -1 && cmbSalida.getSelectedIndex() == -1){
            informes("Debe selecciona una categoría de movimiento antes de registrar un producto");
            return;
        }

        if((producto.getCantidad() < Integer.parseInt(txtCantidad.getValue().toString())) && esSalidaInventario){
            informes("La cantidad de producto a solicitar es superior a la disponible");
            return;
        }

        for (Producto p : productosRegistrar){
            if(producto.getId().equals(p.getId())){
                informes("El producto ya se encuentra para registrarse Registro de movimiento");
                return;
            }
        }

        producto.setCantidad(Integer.parseInt(txtCantidad.getValue().toString()));
        productosRegistrar.add(producto);

        MovimientoDetalle movimientoDetalle = new MovimientoDetalle();

        movimientoDetalle.setIdProducto(producto.getId());
        movimientoDetalle.setCantidad(Integer.parseInt(txtCantidad.getValue().toString()));
        movimientoDetalle.setPrecioUnitario(producto.getPrecioVenta());

        registrosMovimiento.add(movimientoDetalle);

        cargarDatosTabla();
        cargarDatosMovimiento();
        limpiarCampos();
    }

    private void registrarMovimiento(){
        movimientoInventario.setIdEmpleado(sesionActual.getEmpleadoActual().getId());

        conntroladorMov.registrarMovimiento(movimientoInventario, registrosMovimiento);
    }

    private void cargarDatosTabla(){
        String[] columnas = {
                "ID",
                "Nombre",
                "Precio venta",
                "Cantidad",
                "Valor total"
        };
        DefaultTableModel modelo = new DefaultTableModel(columnas, 0);

        for(Producto p : productosRegistrar){
            Object[] fila = {
                    p.getId(),
                    p.getNombre(),
                    String.format("$%.2f",p.getPrecioVenta()),
                    p.getCantidad() ,
                    String.format("$%.2f",p.getCantidad() * p.getPrecioVenta()),
            };
            modelo.addRow(fila);
        }
        tblProductos.setModel(modelo);
    }

    private void datosEntrada(){
        int idEntrada = entradas.get(cmbEntrada.getSelectedItem().toString());
        porcentajeIVA = entradasIVA.get(idEntrada);

        movimientoInventario.setIdCategoriaMov(idEntrada);
        cargarDatosMovimiento();
    }

    private void datosSalida(){
        int idSalida = salidas.get(cmbSalida.getSelectedItem().toString());
        porcentajeIVA = salidasIVA.get(idSalida);

        movimientoInventario.setIdCategoriaMov(idSalida);
        cargarDatosMovimiento();
    }

    private void cargarDatosMovimiento(){
        double SubTotal = 0;
        double IVA = 0;
        double total = 0;

        for (MovimientoDetalle m : registrosMovimiento){

            double precio = m.getPrecioUnitario();
            int cantidad = m.getCantidad();
            double subtotalItem = precio * cantidad;
            double ivaItem = subtotalItem * (porcentajeIVA / 100);
            double totalItem = subtotalItem + ivaItem;

            // Acumular
            SubTotal += subtotalItem;
            IVA += ivaItem;
            total += totalItem;

            m.setPorcentajeIVA(porcentajeIVA);
        }

        lblSubTotal.setText("SubTotal: " + String.format("$%.2f", SubTotal));
        lblPorcentajeIVA.setText("PorcentajeIVA: " + String.format("%.2f",porcentajeIVA));
        lblMontoIVA.setText("Monto de IVA: " + String.format("$%.2f", IVA));
        lblValorTotal.setText("Total: " + String.format("$%.2f", total));
    }

    private void movimientoComoSalida(){
        esSalidaInventario = true;

        productosRegistrar.clear();
        registrosMovimiento.clear();

        cargarDatosTabla();
        lblSubTotal.setText("SubTotal: ");
        lblPorcentajeIVA.setText("PorcentajeIVA: ");
        lblMontoIVA.setText("Monto de IVA: ");
        lblValorTotal.setText("Total: ");
    }

    private void editarProducto(){
        ListSelectionListener listener = new ListSelectionListener() {
            @Override
            public void valueChanged(ListSelectionEvent e) {
                if(!e.getValueIsAdjusting()){
                    int filaIndex = tblProductos.getSelectedRow();
                    if(filaIndex != -1){
                        String idPRoducto = tblProductos.getValueAt(filaIndex, 0).toString();

                        for(MovimientoDetalle m : registrosMovimiento){
                            if(idPRoducto.equals(m.getIdProducto())){
                                txtCodigoProd.setText(m.getIdProducto());
                                txtCantidad.setValue(m.getCantidad());

                                registrosMovimiento.removeIf(mov -> mov.getIdProducto() == idPRoducto);
                                productosRegistrar.removeIf(p -> p.getId() == idPRoducto);

                                cargarDatosTabla();
                                cargarDatosMovimiento();
                                tblProductos.getSelectionModel().removeListSelectionListener(this);
                            }
                        }
                    }
                }
            }
        };

        tblProductos.getSelectionModel().addListSelectionListener(listener);
    }

    private void movimientoComoEntrada(){
        esSalidaInventario = false;

        productosRegistrar.clear();
        registrosMovimiento.clear();

        cargarDatosTabla();
        lblSubTotal.setText("SubTotal: ");
        lblPorcentajeIVA.setText("PorcentajeIVA: ");
        lblMontoIVA.setText("Monto de IVA: ");
        lblValorTotal.setText("Total: ");
    }

    private void limpiarCampos(){
        txtCodigoProd.setText("");
        txtCantidad.setValue(0);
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

    public void informes(String texto){
        JOptionPane.showConfirmDialog(null, texto,
                "Registro de empleado", JOptionPane.OK_OPTION, JOptionPane.INFORMATION_MESSAGE);
    }

    private void regresar(){
        new MenuPrincipal().setVisible(true);
        this.dispose();
    }
}
