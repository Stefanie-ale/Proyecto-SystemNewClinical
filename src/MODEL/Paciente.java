package MODEL;

import java.util.ArrayList;
import java.util.List;

public class Paciente {

    private String cedula;
    private String nombre;
    private int edad;
    private String telefono;
    private String email;
    private String direccion;
    private List<String> historialMedico;

    public Paciente(String cedula, String nombre, int edad, 
                    String telefono, String email, String direccion) {
        this.cedula = cedula;
        this.nombre = nombre;
        this.edad = edad;
        this.telefono = telefono;
        this.email = email;
        this.direccion = direccion;
        this.historialMedico = new ArrayList<>();
    }

    // Agregar entrada al historial
    public void agregarHistorial(String registro) {
        historialMedico.add(registro);
    }

    // Getters y Setters
    public String getCedula() {
         return cedula; 
    }
    public void setCedula(String cedula) { 
        this.cedula = cedula;
    }

    public String getNombre() { 
        return nombre; 
    }
    public void setNombre(String nombre) {
         this.nombre = nombre; 
    }

    public int getEdad() { 
        return edad; 
    }
    public void setEdad(int edad) {
         this.edad = edad;
    }

    public String getTelefono() { 
        return telefono; 
    }
    public void setTelefono(String telefono) {
         this.telefono = telefono; 
    }

    public String getEmail() { 
        return email;
    }
    public void setEmail(String email) { 
        this.email = email; 
    }

    public String getDireccion() { 
        return direccion; 
    }
    public void setDireccion(String direccion) {
         this.direccion = direccion;
    }

    public List<String> getHistorialMedico() {
         return historialMedico; 
    }

    @Override
    public String toString() {
        return "Paciente{cedula='" + cedula + "', nombre='" + nombre + 
               "', edad=" + edad + "}";
    }

    public int getPrioridad() {
        throw new UnsupportedOperationException("Unimplemented method 'getPrioridad'");
    }
}

