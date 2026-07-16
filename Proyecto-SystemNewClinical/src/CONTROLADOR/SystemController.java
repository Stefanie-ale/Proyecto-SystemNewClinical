package CONTROLADOR;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

import INFRAESTRUCTURE.AppException;
import LOGS.Logger;
import MODEL.Doctor;
import MODEL.Paciente;
import MODEL.Rol;
import MODEL.TipoUrgencia;
import MODEL.Turno;
import MODEL.Usuario;
import SERVICES.DoctorService;
import SERVICES.TurnoService;
import TDAS.ABBpacientes;
import TDAS.ColaPrioridad;
import TDAS.Especialidades;

public class SystemController {
    private static SystemController instance;
    private List<Usuario> listaUsuarios; 


    public SystemController() {
          this.listaUsuarios = new ArrayList<>();
        cargarDatosIniciales();
      
        Doctor draGomez = DoctorService.buscarDoctorPorId("2");
        Doctor drMartinez = DoctorService.buscarDoctorPorId("3");
        Doctor drPerez = DoctorService.buscarDoctorPorId("1");
        
       listaUsuarios.add(new Usuario("Juanito", Rol.ADMINISTRADOR, "175527589", "Juan123", null));
       listaUsuarios.add(new Usuario("Ana", Rol.MEDICO, "175527589", "Ana123", draGomez));
       listaUsuarios.add(new Usuario("Juan", Rol.MEDICO, "175527589", "Juan123", drPerez));
       listaUsuarios.add(new Usuario("Stefano", Rol.MEDICO, "098765432", "Stefano123", drMartinez));
       listaUsuarios.add(new Usuario("Carlos", Rol.PACIENTE, "123456789", "Pac", null));
    }
        private static boolean datosYaCargados = false;
        
        public void cargarDatosIniciales() {
            if (datosYaCargados) {
        return; 
    }
           
        DoctorService.agregarDoctor(new Doctor("1", "Dr. Juan Pérez", "Cardiologia", "08:00-16:00"));
        DoctorService.agregarDoctor(new Doctor("2", "Dra. Ana Gómez", "Traumatologia", "09:00-17:00"));
        DoctorService.agregarDoctor(new Doctor("23", "Dra. María López", "Pediatria", "08:00-14:00"));
        DoctorService.agregarDoctor(new Doctor("4", "Dr. Carlos Sánchez", "Dermatologia", "10:00-18:00"));
        DoctorService.agregarDoctor(new Doctor("5", "Dra. Laura Torres", "Neurologia", "08:00-16:00"));
        DoctorService.agregarDoctor(new Doctor("3", "Dr. Stefano Martínez", "Medicina General", "10:00-18:00"));

        datosYaCargados = true;
    }
   
   
    ABBpacientes arbolCentral = new ABBpacientes();

    public ABBpacientes getArbolCentral() {
        return arbolCentral;
    }


    public void setArbolCentral(ABBpacientes arbolCentral) {
        this.arbolCentral = arbolCentral;
    }


    ColaPrioridad colaCentral = new ColaPrioridad();


    public static SystemController getInstance() {
            if (instance == null) {
                instance = new SystemController();
            }
            return instance;
        }

   // Solo registra al paciente, sin turno
public String registrarPacienteEnSistema(String cedula, String nombre, LocalDate fechaNacimiento,
                                           String telefono, String email, String direccion,
                                           String nombreFoto) {
    try {
        Paciente nuevoPaciente = new Paciente(cedula, nombre, fechaNacimiento, telefono, email, direccion, 0, "");
        nuevoPaciente.setNombreArchivoFoto(nombreFoto);
        arbolCentral.insertar(nuevoPaciente);
        System.out.println("ID de memoria del árbol: " + System.identityHashCode(arbolCentral));

        return "Éxito: Paciente registrado correctamente.";
    } catch (NumberFormatException e) {
        return "Error: La fecha de nacimiento debe ser actualizada.";
    }
}

// Agenda el turno para un paciente YA registrado
public String agendarTurno(String cedula, String sintoma, int gravedad) {
    Paciente paciente = arbolCentral.buscarPorCedula(cedula); // ← confirmar nombre real del método de búsqueda en tu BST

    if (paciente == null) {
        return "Error: No se encontró un paciente con cédula " + cedula + ". Regístralo primero.";
    }

    String sintomaLower = sintoma.toLowerCase();
    Especialidades especialidades = new Especialidades();
    String especialidadRequerida = especialidades.determinarEspecialidad(sintomaLower);

    Doctor doctorAsignado = DoctorService.buscarPorEspecialidad(especialidadRequerida);

    if (doctorAsignado == null) {
        return "Error: No hay doctores disponibles para: " + especialidadRequerida;
    }

    paciente.setPrioridad(gravedad);           // ← confirmar setter real
    paciente.setSintoma(sintoma);              // ← confirmar setter real
    paciente.agregarEventoHistorial("Ingreso: " + sintoma + " | Asignado a: " + doctorAsignado.getNombre());

    TipoUrgencia nivelAsignado = switch (gravedad) {
        case 4 -> TipoUrgencia.ALTA;
        case 3 -> TipoUrgencia.MODERADA;
        case 2 -> TipoUrgencia.LEVE;
        default -> TipoUrgencia.BAJA;
    };

    Turno nuevoTurno = new Turno(paciente, doctorAsignado, nivelAsignado);
    colaCentral.insertarConPrioridad(nuevoTurno);
    TurnoService.registrarTurno(nuevoTurno);

    return "Éxito: Turno agendado. Dr. asignado: " + doctorAsignado.getNombre();
}

    public String registrarDoctor(String id, String nombre, String especialidad, String horario) {
        if (nombre.isEmpty() || id.isEmpty()) {
            return "Error: ID y Nombre son obligatorios.";
        }

        Doctor nuevoDoctor = new Doctor(id, nombre, especialidad, horario);
        DoctorService.agregarDoctor(nuevoDoctor);
        
        return "Éxito: Doctor " + nombre + " registrado con especialidad " + especialidad + ".";
    }

    public List<Doctor> obtenerListaDoctoresPorEspecialidad(String especialidad) {
    return DoctorService.obtenerDoctoresPorEspecialidad(especialidad);
    }

    public List<Paciente> obtenerListaPacientes() {
    return arbolCentral.listarTodos(); 
}
    
    public List<Doctor> obtenerReporteDesempeño() {
    return DoctorService.obtenerTodosLosDoctores();
}

public String[] obtenerNombresDoctores() {
    List<Doctor> lista = DoctorService.obtenerTodosLosDoctores();
    String[] nombres = new String[lista.size()];
    for (int i = 0; i < lista.size(); i++) {
        nombres[i] = lista.get(i).getNombre(); 
    }
    return nombres;
}


    
    public Usuario validarLogin(String usuario, String pass) {
        
        for (Usuario u : listaUsuarios) {

            if (u.getNombre().equals(usuario) && u.getContrasena().equals(pass)) {
                return u; 
            }
        }
        return null; 
    }

    
public Turno atenderSiguientePaciente() {
   
    return colaCentral.atender(); 
}


public String cancelarTurno(String idTurno) {
    Turno cancelado = colaCentral.extraerPorId(idTurno);

    if (cancelado == null) {
        throw new AppException("ERR-TURNO-001", "No se encontró el turno con ID: " + idTurno);
    }

    Logger.info("Turno cancelado por admin → " + cancelado, "");
    return "Turno " + idTurno + " cancelado correctamente.";
}

public List<Turno> obtenerTodosLosTurnos() {
    return colaCentral.toList();
}
}


