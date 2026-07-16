package MODEL;

import TDAS.ListaEnlazada;

import java.time.LocalDate;
import java.util.List;

public class Paciente {

    private String cedula;
    private String nombre;
    private LocalDate fechaNacimiento;
    private String telefono;
    private String email;
    private String direccion;
    private int prioridad; 
    private String sintoma;
    private String nombreArchivoFoto;
    private String motivoConsulta;
    
    public String getMotivoConsulta() {
        return motivoConsulta;
    }
    public void setMotivoConsulta(String motivoConsulta) {
        this.motivoConsulta = motivoConsulta;
    }
    public void setNombreArchivoFoto(String nombreArchivoFoto) {
        this.nombreArchivoFoto = nombreArchivoFoto;
    }
    private ListaEnlazada<String> historialMedico;

    public  Paciente (String cedula,String nombre){
         this.cedula = cedula;
        this.nombre = nombre;
    }
    // Constructor actualizado para recibir la gravedad/prioridad
    public Paciente(String cedula, String nombre, LocalDate fechaNacimiento, 
                    String telefono, String email, String direccion, int prioridad, String sintoma) {
        this.cedula = cedula;
        this.nombre = nombre;
        this.fechaNacimiento = fechaNacimiento;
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

    public LocalDate getFechadeNacimiento() { 
        return fechaNacimiento; 
    }


    public void setFechaNacimiento(LocalDate fechaNacimiento) {
         this.fechaNacimiento = fechaNacimiento;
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

    public void agregarEventoHistorial(String evento) {
        this.historialMedico.agregar(evento);
    }

    public List<String> getHistorialMedico() {
         return historialMedico.toList(); 
    }

     public String getSintoma() {
        return sintoma;
    }

    public void setSintoma(String sintoma) {
        this.sintoma = sintoma;
    }
    public String obtenerHistorialFormateado() {

        List<String> lista = this.historialMedico.toList();
    if (this.historialMedico == null || this.historialMedico.isEmpty()) {
        return "No hay registros en el historial médico.";
    }
    
    StringBuilder sb = new StringBuilder();
    for (String entrada : lista) {
        sb.append("• ").append(entrada).append("\n\n");
    }
    return sb.toString();
}
public String getNombreArchivoFoto() {
    return (nombreArchivoFoto == null || nombreArchivoFoto.isEmpty()) 
            ? "default.jpg" : nombreArchivoFoto; // Imagen por defecto si no tiene foto
}
}