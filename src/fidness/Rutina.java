package fidness;

import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;

public class Rutina {

    private String nombre;
    private ArrayList<Ejercicio> ejercicios;

    public Rutina(String nombre) {
        this.nombre = nombre;
        this.ejercicios = new ArrayList<>();
    }

    public void agregarEjercicio(Ejercicio ejercicio) {
        ejercicios.add(ejercicio);
    }

    public void eliminarEjercicio(String nombreEjercicio)
            throws EjercicioNoEncontradoException {

        Ejercicio ejercicioEncontrado = null;

        for (Ejercicio ejercicio : ejercicios) {
            if (ejercicio.getNombre().equalsIgnoreCase(nombreEjercicio)) {
                ejercicioEncontrado = ejercicio;
                break;
            }
        }

        if (ejercicioEncontrado == null) {
            throw new EjercicioNoEncontradoException(
                    "El ejercicio no existe en la rutina."
            );
        }

        ejercicios.remove(ejercicioEncontrado);
    }

    public String mostrarRutina() {

        StringBuilder contenido = new StringBuilder();

        contenido.append("Rutina: ")
                .append(nombre)
                .append("\n\n");

        if (ejercicios.isEmpty()) {
            contenido.append("No hay ejercicios agregados.");
        } else {
            for (Ejercicio ejercicio : ejercicios) {
                contenido.append(ejercicio.mostrarInformacion())
                        .append("\n\n");
            }
        }

        return contenido.toString();
    }

    public void exportarRutina(String nombreArchivo) throws IOException {

        try (FileWriter archivo = new FileWriter(nombreArchivo)) {
            archivo.write(mostrarRutina());
        }
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public ArrayList<Ejercicio> getEjercicios() {
        return ejercicios;
    }
}