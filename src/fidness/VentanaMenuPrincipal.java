package fidness;

import java.awt.BorderLayout;
import java.awt.GridLayout;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;

public class VentanaMenuPrincipal extends JFrame {

    private final Usuario usuario;

    private JLabel etiquetaBienvenida;
    private JButton botonVerEjercicios;
    private JButton botonCrearRutina;
    private JButton botonCerrarSesion;

    public VentanaMenuPrincipal(Usuario usuario) {
        this.usuario = usuario;

        setTitle("Menú principal - Fidness");
        setSize(450, 300);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        crearComponentes();
    }

    private void crearComponentes() {

        etiquetaBienvenida = new JLabel(
                "Bienvenido " + usuario.getNombre(),
                JLabel.CENTER
        );

        botonVerEjercicios = new JButton("Consultar ejercicios");
        botonCrearRutina = new JButton("Crear rutina");
        botonCerrarSesion = new JButton("Cerrar sesión");

        JPanel panelBotones = new JPanel(
                new GridLayout(3, 1, 10, 10)
        );

        panelBotones.add(botonVerEjercicios);
        panelBotones.add(botonCrearRutina);
        panelBotones.add(botonCerrarSesion);

        add(etiquetaBienvenida, BorderLayout.NORTH);
        add(panelBotones, BorderLayout.CENTER);

        botonVerEjercicios.addActionListener(
                e -> abrirVentanaEjercicios()
        );

        botonCrearRutina.addActionListener(
                e -> abrirVentanaCrearRutina()
        );

        botonCerrarSesion.addActionListener(
                e -> cerrarSesion()
        );
    }

    private void abrirVentanaEjercicios() {

        VentanaEjercicios ventanaEjercicios
                = new VentanaEjercicios();

        ventanaEjercicios.setVisible(true);
    }

    private void abrirVentanaCrearRutina() {

        VentanaCrearRutina ventanaRutina
                = new VentanaCrearRutina();

        ventanaRutina.setVisible(true);
    }

    private void cerrarSesion() {

        VentanaInicioSesion ventanaInicio
                = new VentanaInicioSesion();

        ventanaInicio.setVisible(true);
        dispose();
    }
}