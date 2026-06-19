package TDAS;

import java.util.ArrayList;
import java.util.List;

public class ListaEnlazada<T> {
    private Nodo<T> cabeza;
    private int tamanio;

    public ListaEnlazada() {
        this.cabeza = null;
        this.tamanio = 0;
    }

    public boolean isEmpty() {
        return cabeza == null;
    }

    // Agregar al final de la lista
    public void agregar(T valor) {
        Nodo<T> nuevo = new Nodo<>(valor);
        if (isEmpty()) {
            cabeza = nuevo;
        } else {
            Nodo<T> actual = cabeza;
            while (actual.getSiguiente() != null) {
                actual = actual.getSiguiente();
            }
            actual.setSiguiente(nuevo);
        }
        tamanio++;
    }

    // Convertir a una List de Java por si la interfaz gráfica la necesita para recorrer
    public List<T> toList() {
        List<T> listaJava = new ArrayList<>();
        Nodo<T> actual = cabeza;
        while (actual != null) {
            listaJava.add(actual.getValor());
            actual = actual.getSiguiente();
        }
        return listaJava;
    }

    public int getTamanio() {
        return tamanio;
    }
}