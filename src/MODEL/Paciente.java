package MODEL;

import TDAS.ListaEnlazada;
import java.util.List;

public class Paciente {

    private String cedula;
    private String nombre;
    private int edad;
    private String telefono;
    private String email;
    private String direccion;
    private int prioridad; // 1: Normal, 2: Urgencia, 3: Emergencia Crítica
    private ListaEnlazada<String> historialMedico;

    // Constructor actualizado para recibir la gravedad/prioridad
    public Paciente(String cedula, String nombre, int edad, 
                    String telefono, String email, String direccion, int prioridad) {
        this.cedula = cedula;
        this.nombre = nombre;
        this.edad = edad;
        this.telefono = telefono;
        this.email = email;
        this.direccion = direccion;
        this.prioridad = prioridad; // Asignamos la prioridad
        this.historialMedico = new ListaEnlazada<>();
    }

    // Agregar entrada al historial clínico
    public void agregarHistorial(String registro) {
        historialMedico.agregar(registro);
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

    // Método getPrioridad ya no está vacío, ahora retorna el valor real
    public int getPrioridad() {
        return prioridad;
    }
    
    public void setPrioridad(int prioridad) {
        this.prioridad = prioridad;
    }

    public List<String> getHistorialMedico() {
         return historialMedico.toList(); 
    }

    @Override
    public String toString() {
        return "Paciente{cedula='" + cedula + "', nombre='" + nombre + 
               "', prioridad=" + prioridad + "}";
    }
}