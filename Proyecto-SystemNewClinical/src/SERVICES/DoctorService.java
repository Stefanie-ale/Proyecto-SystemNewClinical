package SERVICES;
import TDAS.MapaDoctores;
import TDAS.Nodo;

import java.util.ArrayList;
import java.util.List;

import MODEL.Doctor;

public class DoctorService {
    // Instanciamos tu estructura personalizada en lugar de una lista genérica
    private static MapaDoctores mapaDoctores = new MapaDoctores();
    /**
     * Registra un doctor en la tabla hash personalizada.
     */
    public static void agregarDoctor(Doctor doctor) {
        if (mapaDoctores != null) {
            System.out.println("insertando doctor con ID"+ doctor.getId());
            mapaDoctores.insertar(doctor);
        }
    }
    /**
     * Busca un doctor usando la lógica de dispersión (hash) de la clase MapaDoctores.
     */
    public static Doctor buscarPorEspecialidad(String especialidad) {
        return mapaDoctores.buscarPorEspecialidad(especialidad);
    }
    public static List<Doctor> obtenerTodosLosDoctores() {
    return mapaDoctores.obtenerTodos();
}

    public static List<Doctor> obtenerDoctoresPorEspecialidad(String especialidad) {
    List<Doctor> filtrados = new ArrayList<>();
    Nodo<Doctor>[] tabla = mapaDoctores.getTabla(); // Accedemos a la tabla completa

    // Recorremos CADA celda de la tabla
    for (int i = 0; i < tabla.length; i++) {
        Nodo<Doctor> actual = tabla[i];
        while (actual != null) {
            if (actual.getValor().getEspecialidad().equalsIgnoreCase(especialidad)) {
                filtrados.add(actual.getValor());
            }
            actual = actual.getSiguiente();
        }
    }
    return filtrados;
}

    public static Doctor buscarDoctorPorId(String id) {
        for (Doctor d : obtenerTodosLosDoctores()) {
            if (d.getId().equals(id)) {
                return d;
            }
        }
        return null; // O lanza una excepción si no lo encuentra
    }

}   





