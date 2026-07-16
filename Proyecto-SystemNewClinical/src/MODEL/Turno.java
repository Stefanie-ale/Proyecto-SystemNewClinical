package MODEL;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class Turno implements Comparable<Turno> {
    private static int contador = 1; // genera IDs automáticos
    private String id;
    private Paciente paciente;
    private Doctor doctor;
    private TipoUrgencia urgencia;
    private LocalDateTime horaRegistro;
    public LocalDateTime getHoraRegistro() {
        return horaRegistro;
    }

    public void setHoraRegistro(LocalDateTime horaRegistro) {
        this.horaRegistro = horaRegistro;
    }
    private String estado; // "ESPERA", "EN_ATENCION", "FINALIZADO"
    private boolean finalizado; // permite marcar si el turno ha sido finalizado


    public Turno(Paciente paciente, Doctor doctor, TipoUrgencia urgencia) {
        this.id = "T-" + contador++;
        this.paciente = paciente;
        this.doctor = doctor;
        this.urgencia = urgencia;
        this.horaRegistro = LocalDateTime.now();
        this.estado = "ESPERA";
        this.finalizado = false; 
    }

    // Para que la ColaPrioridad sepa cuál va primero
    @Override
    public int compareTo(Turno otro) {
        return Integer.compare(
            this.urgencia.getNivel(), 
            otro.urgencia.getNivel()
        );
    }
    public boolean isFinalizado() { return finalizado; }
    public void setFinalizado(boolean finalizado) { this.finalizado = finalizado; }
 

    // Getters y Setters
    public String getId() {
         return id; 
        }

    public Paciente getPaciente() {
         return paciente;
         }
    public void setPaciente(Paciente paciente) { 
        this.paciente = paciente;
     }

    public Doctor getDoctor() { 
        return doctor;
     }
    public void setDoctor(Doctor doctor) { 
        this.doctor = doctor; 
    }

    public TipoUrgencia getUrgencia() {
         return urgencia; 
        }
    public void setUrgencia(TipoUrgencia urgencia) {
         this.urgencia = urgencia;
         }

    public String getEstado() {
         return estado;
         }
    public void setEstado(String estado) { 
        this.estado = estado; 
    }

   
    public int getPrioridad() {
    return this.paciente.getPrioridad(); // Delegación de responsabilidad
}
    @Override
    public String toString() {
        return "Turno{id='" + id + 
               "', paciente='" + paciente.getNombre() + 
               "', doctor='" + doctor.getNombre() + 
               "', urgencia=" + urgencia + 
               "', hora='" + getHoraRegistro() + "'}";
    }
}

