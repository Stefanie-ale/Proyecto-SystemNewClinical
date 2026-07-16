package CONTROLADOR;

import java.util.List;

import MODEL.Calificacion;
import MODEL.Paciente;
import MODEL.Turno;
import SERVICES.TurnoService;
import TDAS.ABBpacientes;
import TDAS.ColaPrioridad;

public class PacienteController {
    private static PacienteController instance;

    private SystemController systemController;
    private ABBpacientes arbolCentral;

    public PacienteController(SystemController system) {
      this.systemController=system;
      this.arbolCentral=system.getArbolCentral();
    }

    public static PacienteController getInstance(SystemController system) {
        if (instance == null) {
            instance = new PacienteController(system);
        }
        return instance;
    }

     // Getters
    public ABBpacientes getArbolCentral() { 
        return this.systemController.getArbolCentral(); }
    public ColaPrioridad getColaCentral() { 
        return this.systemController.colaCentral; }

    // Método para obtener el paciente y su historial de forma segura
    public Paciente obtenerPaciente(String cedula) {
        return arbolCentral.buscarPorCedula(cedula);
    }

    // Método para obtener el historial como String (fácil de poner en un JLabel o JTextArea)
    public String obtenerHistorialFormateado(String cedula) {
        Paciente p = arbolCentral.buscarPorCedula(cedula);
        if (p == null) return "Paciente no encontrado.";
        
        List<String> historial = p.getHistorialMedico();
        if (historial == null || historial.isEmpty()) return "No hay registros.";

        StringBuilder sb = new StringBuilder();
        for (String evento : historial) {
            sb.append(" • ").append(evento).append("\n");
        }
        return sb.toString();
    }

    /**
     * Procesa la calificación de un turno.
     * @return String con el resultado de la operación para mostrar en un JOptionPane.
     */
    public String procesarCalificacion(String idTurno, int estrellas, String comentario) {
        // 1. Buscar el turno usando tu servicio existente
        Turno turnoEncontrado = TurnoService.buscarTurno(idTurno);

        // 2. Validaciones
        if (turnoEncontrado == null) {
            return "Error: Turno no encontrado.";
        }
        
        if (!turnoEncontrado.isFinalizado()) {
            return "Error: El turno aún no ha sido finalizado por el médico.";
        }

        // 3. Crear la calificación
        Calificacion nuevaCalif = new Calificacion(
            turnoEncontrado.getPaciente(), 
            turnoEncontrado.getDoctor(), 
            turnoEncontrado, 
            estrellas, 
            comentario
        );

        // 4. Vincular al doctor
        turnoEncontrado.getDoctor().agregarCalificacion(nuevaCalif);

        return "¡Gracias por tu feedback! Tu calificación ha sido registrada exitosamente.";
    }
}
 

