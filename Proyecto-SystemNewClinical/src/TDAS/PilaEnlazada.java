
package TDAS;


public class PilaEnlazada<T> {
 
    private Nodo<T> tope;
 
    public PilaEnlazada() {
        tope = null;
    }
 
    public boolean isEmpty() {
        return tope == null;
    }
 
    // PUSH
    // Inserta un elemento en la pila
    public void push(T valor) {
        Nodo<T> nuevo = new Nodo<>(valor);
        nuevo.setSiguiente(tope);
        tope = nuevo;
        System.out.println("Se apiló: " + valor);
    }
 
    // POP
    // Elimina el elemento del tope
    public T pop() {
        if (tope == null) {
            System.out.println("Pila vacía");
            return null;
        }
        T valor = tope.getValor();
        tope = tope.getSiguiente();
        System.out.println("Se desapiló: " + valor);
        return valor;
    }
 
    // PEEK (ver el tope sin sacarlo, útil para "el último registrado")
    public T peek() {
        if (tope == null) {
            return null;
        }
        return tope.getValor();
    }
 
    // TAMAÑO (útil para contadores, ej. "cuántas tazas de café van")
    public int size() {
        int contador = 0;
        Nodo<T> auxiliar = tope;
        while (auxiliar != null) {
            contador++;
            auxiliar = auxiliar.getSiguiente();
        }
        return contador;
    }
 
    // MOSTRAR
    public void mostrar() {
        if (tope == null) {
            System.out.println("Pila vacía");
        } else {
            System.out.println("Elementos de la pila:");
            Nodo<T> auxiliar = tope;
            while (auxiliar != null) {
                System.out.println(auxiliar.getValor());
                auxiliar = auxiliar.getSiguiente();
            }
        }
    }
 
    /**
     * Devuelve todos los elementos como texto formateado, del tope hacia la base
     * (el más reciente primero). Útil para pintar directamente en un JTextArea.
     */
    
    public String mostrarComoTexto() {
        if (tope == null) {
            return "";
        }
        StringBuilder sb = new StringBuilder();
        Nodo<T> auxiliar = tope;
        while (auxiliar != null) {
            sb.append(" • ").append(auxiliar.getValor()).append("\n");
            auxiliar = auxiliar.getSiguiente();
        }
        return sb.toString();
    }
}