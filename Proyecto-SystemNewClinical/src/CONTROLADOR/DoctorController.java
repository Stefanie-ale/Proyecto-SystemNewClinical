package CONTROLADOR;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;
import MODEL.Doctor;
import MODEL.Paciente;
import MODEL.Turno;
import SERVICES.TurnoService;
import TDAS.ABBpacientes;
import TDAS.ColaPrioridad;


public class DoctorController {
    private static DoctorController instance;
    private Doctor doctorLogueado;
    
    // Tus estructuras de datos
    private SystemController systemController;
    private List<Doctor> listaDoctores = new ArrayList<>();

   
    public DoctorController(SystemController system) {
        this.systemController= system;
    }


    // 2. Método estático para obtener la única instancia
    public static DoctorController getInstance(SystemController system) {
        if (instance == null) {
            instance = new DoctorController(system);
        }
        return instance;
    }

    // Getters
    public ABBpacientes getArbolCentral() { 
        return this.systemController.getArbolCentral(); }
    public ColaPrioridad getColaCentral() { 
        return this.systemController.colaCentral; }

  
    public Paciente buscarPacientePorCedula( String cedula) {
        if (cedula == null || cedula.isEmpty()) {
            return null;
        }
        ABBpacientes arbol= this.systemController.getArbolCentral();
        return arbol.buscarPorCedula(cedula);
    }

    public void agregarDoctor(Doctor d) {
        this.listaDoctores.add(d);
    }

   public Paciente procesarAtencionPaciente(Doctor doctorLogueado) {
    // 1. Acceder a la cola directamente desde el sistema
    ColaPrioridad colaTriaje = this.systemController.colaCentral;

    if (colaTriaje == null || colaTriaje.estaVacia()) {
        System.out.println("DEBUG: La cola está nula o vacía.");
        return null;
    }
    Turno atendido = colaTriaje.extraerPorDoctor(doctorLogueado.getNombre());
    if (atendido == null) {

        System.out.println("NO hay turnos para este doctor");
        return null;
    }

    Paciente paciente = atendido.getPaciente();
        LocalDateTime ahora = LocalDateTime.now();
        DateTimeFormatter formato = DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm");
        String fechaString = ahora.format(formato);

    // 3. Lógica de registro
    String nota = "[" + fechaString + "] Atendido el día de hoy por Dr. " + doctorLogueado.getNombre() + 
                  " con urgencia: " + atendido.getUrgencia();
    paciente.agregarEventoHistorial(nota);

    
    atendido.setEstado("FINALIZADO");
    TurnoService.finalizarTurno(atendido.getId());
    
    return paciente;
}
    public List<Turno> obtenerMisPacientes(ColaPrioridad cola, Doctor doctor) {
        if (doctor == null || doctor.getNombre() == null || doctor.getNombre().isEmpty()) {

            return List.of(); 
        }
    List<Turno> pacientes = cola.filtrarPorDoctor(doctor.getNombre());
    ordenarPorUrgencia(pacientes);
    return pacientes;
}

    public void setDoctorLogueado(Doctor doctor) {
        this.doctorLogueado = doctor;
    }


    /**
 * Ordena la lista de turnos por urgencia (descendente) y,
 * en caso de empate, por fecha de registro más antigua primero.
 * Algoritmo: Bubble Sort - O(n^2)
 */
public void ordenarPorUrgencia(List<Turno> turnos) {
    int n = turnos.size();
    for (int i = 0; i < n - 1; i++) {
        boolean huboIntercambio = false;
        for (int j = 0; j < n - 1 - i; j++) {
            Turno actual = turnos.get(j);
            Turno siguiente = turnos.get(j + 1);

            boolean debeIntercambiar;
            if (actual.getPrioridad() != siguiente.getPrioridad()) {
                debeIntercambiar = actual.getPrioridad() < siguiente.getPrioridad();
            } else {
                debeIntercambiar = actual.getHoraRegistro().isAfter(siguiente.getHoraRegistro());
            }

            if (debeIntercambiar) {
                turnos.set(j, siguiente);
                turnos.set(j + 1, actual);
                huboIntercambio = true;
            }
        }
        if (!huboIntercambio) break;
    }
}


   public void registrarDetalleAtencion(Paciente paciente, String diagnostico, String receta, String proximaConsulta) {
    if (paciente == null) {
        throw new IllegalArgumentException("El paciente no puede ser nulo.");
    }

    LocalDateTime ahora = LocalDateTime.now();
    DateTimeFormatter formato = DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm");
    String fechaString = ahora.format(formato);

    String nota = "[" + fechaString + "] Diagnóstico: " + diagnostico
                + " | Receta: " + receta
                + " | Próxima consulta: " + proximaConsulta;

    paciente.agregarEventoHistorial(nota);

    System.out.println("Historial actualizado para: " + paciente.getNombre());
}

}
















