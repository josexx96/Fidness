package fidness;

public class EjercicioBrazo extends Ejercicio {

    private int cantidadRepeticiones;

    public EjercicioBrazo() {
    }

    public EjercicioBrazo(String nombre, String descripcion,
            int duracionMinutos, String dificultad,
            int cantidadRepeticiones) {

        super(nombre, descripcion, duracionMinutos, dificultad);
        this.cantidadRepeticiones = cantidadRepeticiones;
    }

    @Override
    public String mostrarInformacion() {
        return "Tipo: Brazo"
                + "\nNombre: " + getNombre()
                + "\nDescripción: " + getDescripcion()
                + "\nDuración: " + getDuracionMinutos() + " minutos"
                + "\nDificultad: " + getDificultad()
                + "\nRepeticiones: " + cantidadRepeticiones;
    }

    public int getCantidadRepeticiones() {
        return cantidadRepeticiones;
    }

    public void setCantidadRepeticiones(int cantidadRepeticiones) {
        this.cantidadRepeticiones = cantidadRepeticiones;
    }
}