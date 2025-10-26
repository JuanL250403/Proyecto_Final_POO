package org.catedra.Vistas.forms;

import org.catedra.Modelos.Empleado;
import org.catedra.Modelos.EmpleadoDao;

import javax.swing.*;
import java.awt.*;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.util.HashMap;

public class RegistroUsuario extends JFrame {
    private JTextField txtCodigoEmp;
    private JComboBox cmbCargoEmpleado;
    private JPanel pnlRegistroU;
    private JLabel txtContraEmpleado;
    private JButton btnRegistrarEmp;
    private JButton btnCancelar;
    private JTextField txtPrimerNom;
    private JTextField txtContraEmp;
    private JTextField txtPrimerApe;

    EmpleadoDao controaldorEmp;

    HashMap<String, Integer> cargos = new HashMap<String, Integer>(){{
        put("Administrador", 1);
        put("Vendedor", 2);
        put("Almacenista", 3);
    }};

    public RegistroUsuario(){
        controaldorEmp = new EmpleadoDao();

        initVista();
        btnRegistrarEmp.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {
                registrarUsuario();
            }
        });
        btnCancelar.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {
                regresar();
            }
        });
    }

    private void initVista(){
        this.setContentPane(pnlRegistroU);
        this.setExtendedState(JFrame.MAXIMIZED_BOTH);
        this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        this.setTitle("Registrar usuario");
    }

    private void registrarUsuario(){
        Empleado empleado = new Empleado();


        String idEmpleado = txtCodigoEmp.getText().trim();

        String primerNombre = txtPrimerNom.getText().trim();
        String primerApellido = txtPrimerApe.getText().trim();
        String contrasenia = txtContraEmp.getText().trim();

        if(idEmpleado.isBlank()||primerNombre.isBlank() || primerApellido.isBlank() || contrasenia.isBlank() || cmbCargoEmpleado.getSelectedItem().toString().isBlank()){
            alertas("Campos requeridos vacios");
            return;
        }

        if(idEmpleado.length() > 6){
            informes("El id del empleado no puede ser superior a 6 caracteres");
            return;
        }

        empleado.setId(idEmpleado);
        empleado.setNombre(primerNombre + " " + primerApellido);
        empleado.setContrasenia(contrasenia);
        empleado.setIdCargo(cargos.get(cmbCargoEmpleado.getSelectedItem()));


        boolean registrado = controaldorEmp.registrarEmpleado(empleado);

        if(!registrado){
            informes("Problemas al momento de crear empleado");
            return;
        }

        informes("Empleado registrado correctamente");
    }

    public void alertas(String texto){
        JOptionPane.showConfirmDialog(null, texto,
                "Registro de empleado", JOptionPane.OK_OPTION, JOptionPane.ERROR_MESSAGE);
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
