package fidness;

import java.awt.GridLayout;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JPasswordField;
import javax.swing.JTextField;

public class VentanaInicioSesion extends JFrame {

    private JTextField campoUsuario;
    private JPasswordField campoContrasena;
    private JButton botonIngresar;

    public VentanaInicioSesion() {

        setTitle("Inicio de sesión - Fidness");
        setSize(400, 220);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        crearComponentes();
    }

    private void crearComponentes() {

        JPanel panel = new JPanel(
                new GridLayout(3, 2, 10, 10)
        );

        campoUsuario = new JTextField();
        campoContrasena = new JPasswordField();
        botonIngresar = new JButton("Ingresar");

        panel.add(new JLabel("Usuario:"));
        panel.add(campoUsuario);

        panel.add(new JLabel("Contraseña:"));
        panel.add(campoContrasena);

        panel.add(new JLabel(""));
        panel.add(botonIngresar);

        add(panel);

        botonIngresar.addActionListener(
                e -> iniciarSesion()
        );
    }

    private void iniciarSesion() {

        String usuario = campoUsuario.getText().trim();

        String contrasena = new String(
                campoContrasena.getPassword()
        );

        if (usuario.isEmpty() || contrasena.isEmpty()) {

            JOptionPane.showMessageDialog(
                    this,
                    "Debe completar todos los campos."
            );

            return;
        }

        Usuario usuarioEncontrado
                = GestorDatos.validarUsuario(
                        usuario,
                        contrasena
                );

        if (usuarioEncontrado != null) {

            JOptionPane.showMessageDialog(
                    this,
                    "Bienvenido "
                    + usuarioEncontrado.getNombre()
            );

            VentanaMenuPrincipal ventanaMenu
                    = new VentanaMenuPrincipal(
                            usuarioEncontrado
                    );

            ventanaMenu.setVisible(true);
            dispose();

        } else {

            JOptionPane.showMessageDialog(
                    this,
                    "Usuario o contraseña incorrectos."
            );
        }
    }
}