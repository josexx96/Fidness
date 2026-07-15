package fidness;

import java.util.ArrayList;

public class GestorDatos {

    private static ArrayList<Usuario> usuarios = new ArrayList<>();
    private static ArrayList<Ejercicio> ejercicios = new ArrayList<>();

    public static void cargarDatosIniciales() {

        usuarios.clear();
        ejercicios.clear();

        usuarios.add(
                new Usuario(
                        "José Valderramos",
                        "jose",
                        "1234"
                )
        );

        ejercicios.add(
                new EjercicioPierna(
                        "Sentadilla",
                        "Bajar el cuerpo manteniendo la espalda recta.",
                        10,
                        "Media",
                        "Peso corporal"
                )
        );

        ejercicios.add(
                new EjercicioBrazo(
                        "Curl de bíceps",
                        "Flexionar los brazos utilizando mancuernas.",
                        8,
                        "Baja",
                        12
                )
        );

        ejercicios.add(
                new EjercicioEspalda(
                        "Remo con mancuerna",
                        "Llevar la mancuerna hacia el torso.",
                        10,
                        "Media",
                        "Espalda media"
                )
        );
    }

    public static Usuario validarUsuario(
            String nombreUsuario,
            String contrasena) {

        for (Usuario usuario : usuarios) {
            if (usuario.validarCredenciales(
                    nombreUsuario,
                    contrasena
            )) {
                return usuario;
            }
        }

        return null;
    }

    public static ArrayList<Ejercicio> getEjercicios() {
        return ejercicios;
    }

    public static Ejercicio buscarEjercicio(String nombre)
            throws EjercicioNoEncontradoException {

        for (Ejercicio ejercicio : ejercicios) {
            if (ejercicio.getNombre().equalsIgnoreCase(nombre)) {
                return ejercicio;
            }
        }

        throw new EjercicioNoEncontradoException(
                "No se encontró el ejercicio solicitado."
        );
    }
}