package fidness;

import java.awt.BorderLayout;
import javax.swing.JFrame;
import javax.swing.JScrollPane;
import javax.swing.JTextArea;

public class VentanaEjercicios extends JFrame {

    private JTextArea areaEjercicios;

    public VentanaEjercicios() {

        setTitle("Catálogo de ejercicios - Fidness");
        setSize(550, 450);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);

        crearComponentes();
        mostrarEjercicios();
    }

    private void crearComponentes() {

        areaEjercicios = new JTextArea();
        areaEjercicios.setEditable(false);
        areaEjercicios.setLineWrap(true);
        areaEjercicios.setWrapStyleWord(true);

        add(
                new JScrollPane(areaEjercicios),
                BorderLayout.CENTER
        );
    }

    private void mostrarEjercicios() {

        StringBuilder contenido = new StringBuilder();

        contenido.append("EJERCICIOS DISPONIBLES\n\n");

        for (Ejercicio ejercicio : GestorDatos.getEjercicios()) {

            contenido.append(
                    ejercicio.mostrarInformacion()
            );

            contenido.append("\n");
            contenido.append("------------------------------");
            contenido.append("\n\n");
        }

        areaEjercicios.setText(contenido.toString());
    }
}