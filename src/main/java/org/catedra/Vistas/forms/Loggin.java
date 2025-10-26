package org.catedra.Vistas.forms;

import org.catedra.Controladores.EmpleadoControlador;
import org.catedra.utils.GestionSesion;

import javax.swing.*;
import java.awt.*;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;

public class Loggin extends JFrame {
    private JTextField txtIdEmpleado;
    private JPanel pnlLoggin;
    private JButton enviarButton;
    private JTextField txtContra;

    private EmpleadoControlador controlador;
    private GestionSesion sesion;

    public Loggin(){
        controlador = new EmpleadoControlador();
        sesion = GestionSesion.getInstancia();

        initVista();

        enviarButton.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {
                enviarUsuario();
            }
        });
    }

    private void initVista(){
        this.setContentPane(pnlLoggin);
        this.setExtendedState(JFrame.MAXIMIZED_BOTH);
        this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        this.setTitle("Loggin");
        this.setMinimumSize(new Dimension(JFrame.MAXIMIZED_BOTH,JFrame.MAXIMIZED_BOTH));
    }

    private void enviarUsuario(){
        String idEmpleado = txtIdEmpleado.getText();
        String contrasenia = txtContra.getText();

        if(idEmpleado.isBlank() || contrasenia.isBlank()){
            alertas("Campos reqeridos vacios");
            return;
        }

        boolean logeado = controlador.inicioSesion(idEmpleado, contrasenia);

        if(!logeado){
            alertas("Credenciales incorrectas");
            txtIdEmpleado.setText("");
            txtContra.setText("");
            return;
        }

        JOptionPane.showMessageDialog(null, "Bienvenido " + sesion.getEmpleadoActual().getNombre());

        JFrame menu = new MenuPrincipal();
        menu.setVisible(true);
        this.dispose();
    }

    public static void main(String[] args) {
        new Loggin().setVisible(true);
    }

    public void alertas(String texto){
        JOptionPane.showConfirmDialog(null, texto,
                "Inicio de sesión", JOptionPane.OK_OPTION, JOptionPane.ERROR_MESSAGE);
    }
}
