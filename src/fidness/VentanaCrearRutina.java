package fidness;

import java.awt.BorderLayout;
import java.awt.GridLayout;
import java.io.IOException;
import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTextArea;
import javax.swing.JTextField;

public class VentanaCrearRutina extends JFrame {

    private JTextField campoNombreRutina;
    private JComboBox<String> comboEjercicios;
    private JTextArea areaRutina;

    private JButton botonAgregar;
    private JButton botonEliminar;
    private JButton botonExportar;

    private Rutina rutina;

    public VentanaCrearRutina() {

        setTitle("Crear rutina - Fidness");
        setSize(650, 500);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);

        crearComponentes();
    }

    private void crearComponentes() {

        JPanel panelSuperior = new JPanel(
                new GridLayout(2, 2, 10, 10)
        );

        campoNombreRutina = new JTextField();

        comboEjercicios = new JComboBox<>();

        for (Ejercicio ejercicio : GestorDatos.getEjercicios()) {
            comboEjercicios.addItem(ejercicio.getNombre());
        }

        panelSuperior.add(new JLabel("Nombre de la rutina:"));
        panelSuperior.add(campoNombreRutina);

        panelSuperior.add(new JLabel("Seleccione un ejercicio:"));
        panelSuperior.add(comboEjercicios);

        areaRutina = new JTextArea();
        areaRutina.setEditable(false);
        areaRutina.setLineWrap(true);
        areaRutina.setWrapStyleWord(true);

        botonAgregar = new JButton("Agregar ejercicio");
        botonEliminar = new JButton("Eliminar ejercicio");
        botonExportar = new JButton("Exportar rutina");

        JPanel panelBotones = new JPanel();

        panelBotones.add(botonAgregar);
        panelBotones.add(botonEliminar);
        panelBotones.add(botonExportar);

        add(panelSuperior, BorderLayout.NORTH);
        add(new JScrollPane(areaRutina), BorderLayout.CENTER);
        add(panelBotones, BorderLayout.SOUTH);

        botonAgregar.addActionListener(
                e -> agregarEjercicio()
        );

        botonEliminar.addActionListener(
                e -> eliminarEjercicio()
        );

        botonExportar.addActionListener(
                e -> exportarRutina()
        );
    }

    private void crearRutinaSiEsNecesario() {

        if (rutina == null) {

            String nombre = campoNombreRutina.getText().trim();

            if (nombre.isEmpty()) {
                nombre = "Mi rutina";
            }

            rutina = new Rutina(nombre);
        }
    }

    private void agregarEjercicio() {

        crearRutinaSiEsNecesario();

        String nombreEjercicio
                = (String) comboEjercicios.getSelectedItem();

        try {

            Ejercicio ejercicio
                    = GestorDatos.buscarEjercicio(
                            nombreEjercicio
                    );

            rutina.agregarEjercicio(ejercicio);

            areaRutina.setText(
                    rutina.mostrarRutina()
            );

        } catch (EjercicioNoEncontradoException e) {

            JOptionPane.showMessageDialog(
                    this,
                    e.getMessage()
            );
        }
    }

    private void eliminarEjercicio() {

        crearRutinaSiEsNecesario();

        String nombreEjercicio
                = (String) comboEjercicios.getSelectedItem();

        try {

            rutina.eliminarEjercicio(nombreEjercicio);

            areaRutina.setText(
                    rutina.mostrarRutina()
            );

        } catch (EjercicioNoEncontradoException e) {

            JOptionPane.showMessageDialog(
                    this,
                    e.getMessage()
            );
        }
    }

    private void exportarRutina() {

        crearRutinaSiEsNecesario();

        try {

            rutina.exportarRutina(
                    "rutina_fidness.txt"
            );

            JOptionPane.showMessageDialog(
                    this,
                    "Rutina exportada correctamente."
            );

        } catch (IOException e) {

            JOptionPane.showMessageDialog(
                    this,
                    "No fue posible exportar la rutina."
            );
        }
    }
}