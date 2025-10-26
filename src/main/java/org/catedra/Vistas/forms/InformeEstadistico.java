package org.catedra.Vistas.forms;

import org.catedra.Controladores.EmpleadoControlador;
import org.catedra.Controladores.MovimientoControlador;
import org.catedra.utils.DBUtil;
import org.catedra.utils.GestionSesion;
import org.jfree.chart.ChartFactory;
import org.jfree.chart.ChartPanel;
import org.jfree.chart.JFreeChart;
import org.jfree.chart.ChartFactory;
import org.jfree.chart.ChartPanel;
import org.jfree.chart.JFreeChart;
import org.jfree.chart.axis.NumberAxis;
import org.jfree.chart.axis.NumberTickUnit;
import org.jfree.chart.plot.Plot;
import org.jfree.chart.plot.PlotOrientation;
import org.jfree.chart.plot.XYPlot;
import org.jfree.data.category.CategoryDataset;
import org.jfree.data.category.DefaultCategoryDataset;
import org.jfree.data.general.DefaultPieDataset;
import org.jfree.data.xy.XYSeries;
import org.jfree.data.xy.XYSeriesCollection;

import javax.swing.*;
import java.awt.*;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.util.HashMap;
import java.util.Map;

public class InformeEstadistico extends JFrame {
    private JPanel pnlEntrada;
    private JPanel pnlEncabezado;
    private JButton btnMenu;
    private JLabel lblUsuario;
    private JLabel lblRol;
    private JPanel pnlmenu;
    private JButton btnRSalidas;
    private JButton btnRUsuario;
    private JPanel pnlDatos;
    private JPanel pnlInformeEs;
    private JButton btnREntradas;
    private JButton btnDInventario;
    private JButton btnEstadisticas;
    private JButton btncerrarSesión;
    private JButton btnInicio;

    private GestionSesion sesionActual;
    private EmpleadoControlador controlador;
    private MovimientoControlador controladorMov;

    public InformeEstadistico(){
        sesionActual = GestionSesion.getInstancia();
        controlador = new EmpleadoControlador();
        controladorMov = new MovimientoControlador();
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
        this.setContentPane(pnlInformeEs);
        this.setExtendedState(JFrame.MAXIMIZED_BOTH);
        this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        this.setTitle("Informe estadistico");

        pnlmenu.setVisible(false);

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

        HashMap<Integer, Double> entradas = new HashMap<>();

        entradas = controladorMov.obtenerEntradasAnio("2025");

        XYSeries serieEntradas = new XYSeries("Entradas");

        for(Map.Entry<Integer, Double> e: entradas.entrySet()){
            serieEntradas.add(e.getKey(), e.getValue());
        }

        XYSeries serieSalidas = new XYSeries("Ventas");

        HashMap<Integer, Double> salidas = new HashMap<>();

        salidas = controladorMov.obtenerSalidasAnio("2025");

        for(Map.Entry<Integer, Double> e: salidas.entrySet()){
            serieSalidas.add(e.getKey(), e.getValue());
        }

        XYSeriesCollection coleccion = new XYSeriesCollection();
        coleccion.addSeries(serieEntradas);
        coleccion.addSeries(serieSalidas);

        JFreeChart chart = ChartFactory.createXYLineChart(
                "Los movimientos que se han realizado este año",
                "Meses",
                "Ingresos/Inversiones",
                coleccion, // Dataset
                PlotOrientation.VERTICAL,
                true,
                false,
                false
        );

        final XYPlot plot = (XYPlot) chart.getPlot();

        final NumberAxis domainAxis = (NumberAxis)plot.getDomainAxis();

        domainAxis.setTickUnit(new NumberTickUnit(1));
        domainAxis.setRange(1, 12);

        ChartPanel chartPanelInstance = new ChartPanel(chart);
        pnlDatos.setLayout(new java.awt.BorderLayout());
        pnlDatos.add(chartPanelInstance);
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
