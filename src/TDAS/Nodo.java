package TDAS;

/**
     * Crea un nuevo nodo con el valor especificado,esta clase sera utilizada para las estructuras de datos como arboles,
     * listas enlazadas y colas, permitiendo almacenar cualquier tipo de dato gracias al uso de genericos.
     * @param valor El valor del nodo
     */

public class Nodo<T> {

    private T valor;
    private Nodo<T> izquierdo;
    private Nodo<T> derecho;
    private Nodo<T> siguiente;

    public Nodo(T valor) {
        this.valor = valor;
        this.izquierdo = null;
        this.derecho = null;
        this.siguiente = null;
    }

    // getters y setters
    public T getValor() { 
        return valor;
    }
    public void setValor(T valor) { 
        this.valor = valor; 
    }
    public Nodo<T> getIzquierdo() { 
        return izquierdo; 
    }
    public void setIzquierdo(Nodo<T> izquierdo) { 
        this.izquierdo = izquierdo; 
    }
    public Nodo<T> getDerecho() { 
        return derecho; 
    }
    public void setDerecho(Nodo<T> derecho) { 
        this.derecho = derecho; 
    }
    public Nodo<T> getSiguiente() { 
        return siguiente; 
    }
    public void setSiguiente(Nodo<T> siguiente) { 
        this.siguiente = siguiente; 
    }
}

