package fidness;

public class Usuario {

    private String nombre;
    private String nombreUsuario;
    private String contrasena;

    public Usuario() {
    }

    public Usuario(String nombre, String nombreUsuario, String contrasena) {
        this.nombre = nombre;
        this.nombreUsuario = nombreUsuario;
        this.contrasena = contrasena;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getNombreUsuario() {
        return nombreUsuario;
    }

    public void setNombreUsuario(String nombreUsuario) {
        this.nombreUsuario = nombreUsuario;
    }

    public String getContrasena() {
        return contrasena;
    }

    public void setContrasena(String contrasena) {
        this.contrasena = contrasena;
    }

    public boolean validarCredenciales(String usuario, String clave) {
        return nombreUsuario.equals(usuario)
                && contrasena.equals(clave);
    }
}