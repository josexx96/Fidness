package fidness;

import javax.swing.SwingUtilities;

public class Main {

    public static void main(String[] args) {

        GestorDatos.cargarDatosIniciales();

        SwingUtilities.invokeLater(() -> {

            VentanaInicioSesion ventanaInicio
                    = new VentanaInicioSesion();

            ventanaInicio.setVisible(true);
        });
    }
}