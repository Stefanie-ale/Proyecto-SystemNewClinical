package SERVICES;
import java.util.ArrayList;
import java.util.List;
import MODEL.Turno;

public class TurnoService {
    // Aquí deberías tener la referencia a tu cola o lista de turnos
    private static List<Turno> historialTurnos = new ArrayList<>();

    public static void registrarTurno(Turno t) {
        historialTurnos.add(t);
    }

    public static Turno buscarTurno(String id) {
        for (Turno turno : historialTurnos) {
            System.out.println("DEBUG: Comparando con ID: " + turno.getId());
            if (turno.getId().trim().equalsIgnoreCase(id.trim())) {
                return turno;
            }
        }
        return null;
    }
    public static void finalizarTurno(String idTurno) {
    Turno t = buscarTurno(idTurno); // Usas el método que ya tienes
    if (t != null) {
        t.setFinalizado(true);
        System.out.println("Turno " + idTurno + " marcado como finalizado con éxito.");
    } else {
        System.out.println("Error: No se encontró el turno.");
    }
}

public static List<Turno> obtenerTurnosPorCedula(String cedula) {
    List<Turno> turnosDelPaciente = new ArrayList<>();
    
    for (Turno t : historialTurnos) { 
        if (t.getPaciente().getCedula().equals(cedula)) {
            turnosDelPaciente.add(t);
        }
    }
    return turnosDelPaciente;
}

public static List<Turno> obtenerTurnosPorPaciente(String cedula) {
    List<Turno> misTurnos = new ArrayList<>();
    for (Turno t : historialTurnos) {
        // Comparamos la cédula del paciente del turno con la del usuario logueado
        if (t.getPaciente().getCedula().equals(cedula)) {
            misTurnos.add(t);
        }
    }
    return misTurnos;
}
}



