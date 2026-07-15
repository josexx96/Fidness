package fidness;

public class EjercicioEspalda extends Ejercicio {

    private String zonaTrabajada;

    public EjercicioEspalda() {
    }

    public EjercicioEspalda(String nombre, String descripcion,
            int duracionMinutos, String dificultad,
            String zonaTrabajada) {

        super(nombre, descripcion, duracionMinutos, dificultad);
        this.zonaTrabajada = zonaTrabajada;
    }

    @Override
    public String mostrarInformacion() {
        return "Tipo: Espalda"
                + "\nNombre: " + getNombre()
                + "\nDescripción: " + getDescripcion()
                + "\nDuración: " + getDuracionMinutos() + " minutos"
                + "\nDificultad: " + getDificultad()
                + "\nZona trabajada: " + zonaTrabajada;
    }

    public String getZonaTrabajada() {
        return zonaTrabajada;
    }

    public void setZonaTrabajada(String zonaTrabajada) {
        this.zonaTrabajada = zonaTrabajada;
    }
}