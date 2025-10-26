package org.catedra.Vistas.forms;

import org.catedra.Controladores.MovimientoControlador;
import org.catedra.Modelos.MovimientoDetalle;
import org.catedra.Modelos.MovimientoInventario;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.util.*;
import java.util.ArrayList;

public class DetallesMovimiento extends JFrame {
    private JPanel pnlMovimientoDetalle;
    private JButton btnRegresar;
    private JTable tblDetalles;
    private JLabel txtTipoMovimiento;
    private JLabel txtCategoria;
    private JLabel txtSubTotal;
    private JLabel txtCalculoIVA;
    private JLabel txtTotal;
    private JLabel txtEmpleado;

    private MovimientoControlador controladorMov;

    private List<MovimientoDetalle> movimientosDetalles = new ArrayList<>();

    public DetallesMovimiento(int idMov){
        controladorMov = new MovimientoControlador();

        movimientosDetalles = controladorMov.obtenerDetallesMovimiento(idMov);

        initVista();
        cargarDatosDetalle(idMov);
        btnRegresar.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {
                regresar();
            }
        });
    }

    private void initVista(){
        this.setContentPane(pnlMovimientoDetalle);
        this.setExtendedState(JFrame.MAXIMIZED_BOTH);
        this.setTitle("Editar producto");

    }

    private void cargarDatosDetalle(int idMov){
        String[] columnas = {
                "ID de producto",
                "Nombre producto",
                "Cantidad",
                "Precio de venta",
                "Subtotal",
                "Porcentaje de IVA",
                "Calculo IVA",
                "Total"
        };
        DefaultTableModel modelo = new DefaultTableModel(columnas, 0);

        for(MovimientoDetalle m : movimientosDetalles){
            Object[] fila = {
                    m.getIdProducto(),
                    m.getNombreProducto(),
                    m.getCantidad(),
                    String.format("$%.2f",m.getPrecioUnitario()),
                    String.format("$%.2f",m.getSubTotal()),
                    String.format("%.2f",m.getPorcentajeIVA()),
                    String.format("$%.2f",m.getIVA()),
                    String.format("$%.2f",m.getTotal())
            };
            modelo.addRow(fila);
        }
        tblDetalles.setModel(modelo);

        MovimientoInventario movimientoInventario = controladorMov.obtenerMovimientoInventarioID(idMov);

        txtEmpleado.setText(movimientoInventario.getNombreEmpleado());
        txtCategoria.setText(movimientoInventario.getCategoriaMov());
        txtTipoMovimiento.setText(movimientoInventario.getTipoMov());

        double SubTotal = 0;
        double montoIVA = 0;
        double total = 0;

        for(MovimientoDetalle m : movimientosDetalles){
            SubTotal += m.getSubTotal();
            montoIVA += m.getIVA();
            total += m.getTotal();
        }

        if(montoIVA == 0){
            txtSubTotal.setText(String.format("$%.2f", SubTotal));
            txtCalculoIVA.setText("IVA no aplicado");
            txtTotal.setText(String.format("$%.2f", total));
            return;
        }

        txtSubTotal.setText(String.format("$%.2f", SubTotal));
        txtCalculoIVA.setText(String.format("$%.2f", montoIVA));
        txtTotal.setText(String.format("$%.2f", total));
    }

    private void regresar(){
        new ListadoMovimientos().setVisible(true);
        this.dispose();
    }
}
