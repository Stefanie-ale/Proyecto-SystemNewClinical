package MODEL;
public class Usuario {
    private String nombre;
    private Rol rol;
    private String cedula;
    private String contrasena;
    private Doctor doctor; // Referencia al doctor asociado, si aplica

   

    public Doctor getDoctor() {
        return doctor;
    }

    public void setDoctor(Doctor doctor) {
        this.doctor = doctor;
    }

    public Usuario(String nombre, Rol rol, String cedula, String contrasena) {
        this.nombre = nombre;
        this.rol = rol;
        this.cedula = cedula;
        this.contrasena = contrasena;
        this.doctor = null;
    }

      public Usuario(String nombre, Rol rol, String cedula, String contrasena, Doctor doctor) {
        this.nombre = nombre;
        this.rol = rol;
        this.cedula = cedula;
        this.contrasena = contrasena;
        this.doctor = doctor; 
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public Rol getRol() {
        return rol;
    }

    public void setRol(Rol rol) {
        this.rol = rol;
    }

    public String getCedula() {
        return cedula;
    }

    public void setCedula(String cedula) {
        this.cedula = cedula;
    }

    public String getContrasena() {
        return contrasena;
    }

    public void setContrasena(String contrasena) {
        this.contrasena = contrasena;
    }
public boolean verificarPassword(String intento) {
        return this.contrasena.equals(intento);
    }

}
