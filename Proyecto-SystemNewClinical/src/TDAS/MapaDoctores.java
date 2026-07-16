package TDAS;

import java.util.ArrayList;
import java.util.List;

import MODEL.Doctor;

public class MapaDoctores {

    private int tamano = 10;
    // Un arreglo de "cabeceras" de listas enlazadas
    private static Nodo<Doctor>[] tabla= new Nodo[10];


    public static void setTabla (Nodo<Doctor>[] tabla) {
        MapaDoctores.tabla = tabla;
    }

    public int calcularHash(String clave) {
        return Math.abs(clave.hashCode()) % tamano;
    }

    public void insertar(Doctor doctor) {
        int indice = calcularHash(doctor.getEspecialidad());
        Nodo<Doctor> nuevoNodo = new Nodo<>(doctor);
        
        nuevoNodo.setSiguiente( tabla[indice]);
        tabla[indice] = nuevoNodo;
    }

    public Doctor buscarPorEspecialidad(String especialidad) {
        int indice = calcularHash(especialidad);
        Nodo<Doctor> actual = tabla[indice];
            while (actual != null) {
                if (actual.getValor().getEspecialidad().equalsIgnoreCase(especialidad)) {
                    return actual.getValor();
                }
                actual = actual.getSiguiente();
            }
        return null;
    }

    public List<Doctor> obtenerTodos() {
        List<Doctor> todos = new ArrayList<>();
        for (int i = 0; i < tamano; i++) {
        
            Nodo<Doctor> actual = tabla[i];
        while (actual != null) {
            todos.add(actual.getValor());
            actual = actual.getSiguiente();
        }
    }
         return todos;
    }
    public Nodo<Doctor>[] getTabla() {
        return tabla;
    }



    public Doctor buscarPorId(String id) {
    int indice = calcularHash(id); 
    
    Nodo<Doctor> actual = tabla[indice];
    
    while (actual != null) {

        if (actual.getValor().getId().equals(id)) {
            return actual.getValor();
        }
        actual = actual.getSiguiente();
    }
    
    return null;
}
}



