package fidness;

public class EjercicioPierna extends Ejercicio {

    private String equipoNecesario;

    public EjercicioPierna() {
    }

    public EjercicioPierna(String nombre, String descripcion,
            int duracionMinutos, String dificultad,
            String equipoNecesario) {

        super(nombre, descripcion, duracionMinutos, dificultad);
        this.equipoNecesario = equipoNecesario;
    }

    @Override
    public String mostrarInformacion() {
        return "Tipo: Pierna"
                + "\nNombre: " + getNombre()
                + "\nDescripción: " + getDescripcion()
                + "\nDuración: " + getDuracionMinutos() + " minutos"
                + "\nDificultad: " + getDificultad()
                + "\nEquipo: " + equipoNecesario;
    }

    public String getEquipoNecesario() {
        return equipoNecesario;
    }

    public void setEquipoNecesario(String equipoNecesario) {
        this.equipoNecesario = equipoNecesario;
    }
}