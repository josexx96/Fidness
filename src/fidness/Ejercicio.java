package fidness;

public abstract class Ejercicio {

    private String nombre;
    private String descripcion;
    private int duracionMinutos;
    private String dificultad;

    public Ejercicio() {
    }

    public Ejercicio(String nombre, String descripcion,
            int duracionMinutos, String dificultad) {

        this.nombre = nombre;
        this.descripcion = descripcion;
        this.duracionMinutos = duracionMinutos;
        this.dificultad = dificultad;
    }

    public abstract String mostrarInformacion();

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getDescripcion() {
        return descripcion;
    }

    public void setDescripcion(String descripcion) {
        this.descripcion = descripcion;
    }

    public int getDuracionMinutos() {
        return duracionMinutos;
    }

    public void setDuracionMinutos(int duracionMinutos) {
        this.duracionMinutos = duracionMinutos;
    }

    public String getDificultad() {
        return dificultad;
    }

    public void setDificultad(String dificultad) {
        this.dificultad = dificultad;
    }
}