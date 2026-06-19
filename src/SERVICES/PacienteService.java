package SERVICES;

import INFRAESTRUCTURE.AppException;
import MODEL.Paciente;
import TDAS.ABBpacientes;
import java.util.List;

public class PacienteService {

    private ABBpacientes arbolPacientes;

    public PacienteService() {
        this.arbolPacientes = new ABBpacientes();
    }

    // Registrar un nuevo paciente en el sistema (en el ABB)
    public void registrarPaciente(Paciente paciente) {
        arbolPacientes.insertar(paciente);
    }

    // Buscar un paciente por su cédula de forma eficiente
    public Paciente obtenerPaciente(String cedula) {
        Paciente paciente = arbolPacientes.buscarPorCedula(cedula);
        if (paciente == null) {
            throw new AppException("ERR-SRV-001", "El paciente con cédula " + cedula + " no está registrado.");
        }
        return paciente;
    }

    // Eliminar un paciente del sistema
    public void eliminarPaciente(String cedula) {
        arbolPacientes.eliminar(cedula);
    }

    // Listar todos los pacientes ordenados por cédula
    public List<Paciente> obtenerTodosLosPacientes() {
        return arbolPacientes.listarTodos();
    }

    // Agregar un registro al historial clínico (Lista Enlazada interna del paciente)
    public void agregarHistorialClinico(String cedula, String registro) {
        Paciente paciente = obtenerPaciente(cedula);
        paciente.agregarHistorial(registro);
    }
}