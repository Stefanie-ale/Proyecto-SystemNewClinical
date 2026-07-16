package MODEL;

import java.util.ArrayList;
import java.util.List;

public class Doctor {

    private String id;
    private String nombre;
    private String especialidad;
    private boolean disponible;
    private String horario;
    private List<Turno> historialAtenciones;
//Constructor de la clase Doctor
    public Doctor(String id, String nombre, String especialidad, String horario) {
        this.id = id;
        this.nombre = nombre;
        this.especialidad = especialidad;
        this.horario = horario;
    // metodo para establecer la disponibilidad del doctor, por defecto se establece como disponible    
        this.disponible = true; 
    }
    
    // Getters y Setters
    public String getId() { return id; }
    public void setId(String id) { this.id = id; }

    public String getNombre() { return nombre; }
    public void setNombre(String nombre) { this.nombre = nombre; }

    public String getEspecialidad() { return especialidad; }
    public void setEspecialidad(String especialidad) { this.especialidad = especialidad; }

    public boolean isDisponible() { return disponible; }
    public void setDisponible(boolean disponible) { this.disponible = disponible; }

    public String getHorario() { return horario; }
    public void setHorario(String horario) { this.horario = horario; }


     // Metodo para agregar un turno al historial de atenciones del doctor

    public void agregarAtencion(Turno turno) {
    historialAtenciones.add(turno);
    }

    public List<Turno> getHistorialAtenciones() {
    return historialAtenciones;
    }

    public int getTotalAtenciones() {
    return historialAtenciones.size();
    }

    private List<Calificacion> listaCalificaciones = new ArrayList<>();

    public void agregarCalificacion(Calificacion c) {
        this.listaCalificaciones.add(c);
    }

    public double getPromedioEstrellas() {
        return listaCalificaciones.stream()
                .mapToInt(Calificacion::getEstrellas)
                .average()
                .orElse(0.0);
    }
    @Override
    public String toString() {
        return "Doctor{id='" + id + "', nombre='" + nombre + 
               "', especialidad='" + especialidad + 
               "', disponible=" + disponible + "}";
    }
}

