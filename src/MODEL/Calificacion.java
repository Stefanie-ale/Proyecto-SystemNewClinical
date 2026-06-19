package MODEL;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
public class Calificacion {
    private static int contador = 1;
    private String id;
    private Paciente paciente;
    private Doctor doctor;
    private Turno turno;
    private int estrellas;      // 1 al 5
    private String comentario;
    private LocalDateTime fecha;

    public Calificacion(Paciente paciente, Doctor doctor, 
                        Turno turno, int estrellas, String comentario) {
        this.id = "CAL-" + contador++;
        this.paciente = paciente;
        this.doctor = doctor;
        this.turno = turno;
        this.estrellas = estrellas;
        this.comentario = comentario;
        this.fecha = LocalDateTime.now();
    }

    // Getters
    public String getId() { return id; }
    public Paciente getPaciente() { return paciente; }
    public Doctor getDoctor() { return doctor; }
    public Turno getTurno() { return turno; }
    public int getEstrellas() { return estrellas; }
    public String getComentario() { return comentario; }
    public String getFecha() {
        return fecha.format(DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm"));
    }

    // Setters
    public void setEstrellas(int estrellas) {
        if (estrellas >= 1 && estrellas <= 5)
            this.estrellas = estrellas;
    }
    public void setComentario(String comentario) { 
        this.comentario = comentario; 
    }

    @Override
    public String toString() {
        return "Calificacion{id='" + id +
               "', doctor='" + doctor.getNombre() +
               "', estrellas=" + estrellas +
               "', comentario='" + comentario + "'}";
    }
}

