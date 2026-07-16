package TDAS;
import MODEL.Turno;
import java.util.ArrayList;
import java.util.List;
import LOGS.Logger;

import INFRAESTRUCTURE.AppException;

public class ColaPrioridad {
    public int tamanio;
    public boolean estaVacia() {
        return frente == null;
    }
    private Nodo<Turno> frente;

   public void insertarConPrioridad(Turno paciente) {
    Nodo<Turno> nuevo = new Nodo<>(paciente);
    tamanio++;

    if (estaVacia() || tieneMayorPrioridad(paciente, frente.getValor())) {
        nuevo.setSiguiente(frente);
        frente = nuevo;
    } else {
        Nodo<Turno> actual = frente;
        while (actual.getSiguiente() != null && 
               tieneMayorPrioridad(actual.getSiguiente().getValor(), paciente)) {
            actual = actual.getSiguiente();
        }
        nuevo.setSiguiente(actual.getSiguiente());
        actual.setSiguiente(nuevo);
    }
}

/**
 * Determina si 'nuevo' tiene mayor prioridad que 'existente'.
 * Criterio 1: mayor nivel de urgencia (getPrioridad())
 * Criterio 2 (desempate): mayor edad
 */
private boolean tieneMayorPrioridad(Turno nuevo, Turno existente) {
    if (nuevo.getPrioridad() != existente.getPrioridad()) {
        return nuevo.getPrioridad() > existente.getPrioridad();
    }
    // Empate en urgencia → desempata por edad
    return nuevo.getPaciente().getFechadeNacimiento().isBefore (existente.getPaciente().getFechadeNacimiento());
}

    public Turno verSiguiente() {
        return estaVacia() ? null : frente.getValor();
    }
// metodo para obtener el primer paciente sin eliminarlo de la cola
  public Turno verPrimero() {
    if (estaVacia()) return null;
    return frente.getValor();
}
// metodo para obtener el tamaño de la cola
    public int getTamanio() {
        return tamanio;
}

public List<Turno> filtrarPorDoctor(String nombreDoctor) {
    List<Turno> turnosDelDoctor = new ArrayList<>();
    Nodo<Turno> actual = frente; // Asumiendo que 'frente' es el inicio de tu lista

    while (actual != null) {
        if (actual.getValor().getDoctor().getNombre().equalsIgnoreCase(nombreDoctor)) {
            turnosDelDoctor.add(actual.getValor());
        }
        actual = actual.getSiguiente();
    }
    return turnosDelDoctor;
}

public Turno atender() {
            if (estaVacia()) {
                throw new AppException("ERR-COLA-001", "No hay pacientes en espera para atender");
            }

            Turno pacienteAtendido = frente.getValor();
            frente = frente.getSiguiente();
            tamanio--;

            Logger.info("Paciente atendido → turno: " + pacienteAtendido, "");
            return pacienteAtendido;
    }



public Turno extraerPorDoctor(String nombreDoctor) {
    if (frente == null) return null;

    // 1. Verificamos si el primero es el buscado
    if (frente.getValor().getDoctor().getNombre().trim().equalsIgnoreCase(nombreDoctor.trim())) {
        Turno encontrado = frente.getValor();
        frente = frente.getSiguiente();
        tamanio--;
        return encontrado;
    }

   
    // 2. Recorrido seguro hasta el final
    Nodo<Turno> actual = frente;
    // La clave está en no detenerse antes de tiempo
    while (actual.getSiguiente() != null) {
        if (actual.getSiguiente().getValor().getDoctor().getNombre().trim().equalsIgnoreCase(nombreDoctor.trim())) {
            Turno encontrado = actual.getSiguiente().getValor();
            
            // Si el siguiente es el último, setSiguiente(null) funcionará perfecto
            actual.setSiguiente(actual.getSiguiente().getSiguiente());
            tamanio--;
            return encontrado;
        }
        actual = actual.getSiguiente();
    }
    
    return null;
    }
 

    public Turno extraerPorId(String idTurno) {
    if (frente == null) return null;

    if (frente.getValor().getId().equalsIgnoreCase(idTurno)) {
        Turno encontrado = frente.getValor();
        frente = frente.getSiguiente();
        tamanio--;
        return encontrado;
    }

    Nodo<Turno> actual = frente;
    while (actual.getSiguiente() != null) {
        if (actual.getSiguiente().getValor().getId().equalsIgnoreCase(idTurno)) {
            Turno encontrado = actual.getSiguiente().getValor();
            actual.setSiguiente(actual.getSiguiente().getSiguiente());
            tamanio--;
            return encontrado;
        }
        actual = actual.getSiguiente();
    }
    return null;
}

/**
 * Devuelve todos los turnos de la cola en su orden actual (por prioridad),
 * sin eliminarlos ni modificar la estructura.
 */
public List<Turno> toList() {
    List<Turno> turnos = new ArrayList<>();
    Nodo<Turno> actual = frente;

    while (actual != null) {
        turnos.add(actual.getValor());
        actual = actual.getSiguiente();
    }
    return turnos;
}
}
















