package TDAS;

public class Cola<T> {
 
    private Nodo<T> inicioPtr; // Representa el HEAD (quien será atendido)
    private Nodo<T> finalPtr;  // Representa el TAIL (el último en llegar)
 
    // Constructor: Inicializa una cola vacía
    public Cola() {
        this.inicioPtr = null;
        this.finalPtr = null;
    }
 
    /**
     * Verifica si la cola no tiene elementos.
     * Si el inicio es nulo, no hay nadie en la fila.
     */
    public boolean estaVacia() {
        return (inicioPtr == null);
    }
 
    /**
     * Operación "Encolar" (mete): Agrega un elemento al final.
     */
    public void mete(T elemento) {
        Nodo<T> nuevoNodo = new Nodo<>(elemento); // Crear el nuevo nodo
 
        if (estaVacia()) {
            // Si la cola está vacía, el nuevo es el primero
            inicioPtr = nuevoNodo;
        } else {
            // Si hay gente, el que era el último ahora apunta al nuevo
            finalPtr.setSiguiente(nuevoNodo);
        }
        // En ambos casos, el nuevo nodo se convierte en el nuevo final (TAIL)
        finalPtr = nuevoNodo;
    }
 
    /**
     * Operación "Desencolar" (saca): Atiende al elemento del frente.
     */
    public T saca() {
        if (estaVacia()) {
            return null; // No hay nadie a quien atender
        }
 
        // 1. Guardar el dato que vamos a devolver
        T aux = inicioPtr.getValor();
 
        // 2. Mover el inicio (HEAD) al siguiente nodo
        inicioPtr = inicioPtr.getSiguiente();
 
        // 3. Si después de moverlo el inicio es nulo, la cola quedó vacía
        if (inicioPtr == null) {
            finalPtr = null;
        }
 
        return aux; // Retornar el elemento que salió
    }
 
    /**
     * Recorre la cola desde el inicio hasta el final para mostrar los datos.
     */
    public void muestra() {
        if (estaVacia()) {
            System.out.println("La cola está vacía.");
            return;
        }
        Nodo<T> actual = inicioPtr; // Puntero auxiliar para recorrer
        while (actual != null) {
            System.out.println("-> " + actual.getValor());
            actual = actual.getSiguiente(); // Avanzar al siguiente nodo
        }
    }
 
    /**
     * Cuenta cuántos nodos hay actualmente en la estructura.
     */
    public int cantidadElementos() {
        int contador = 0;
        Nodo<T> actual = inicioPtr;
        while (actual != null) {
            contador++;
            actual = actual.getSiguiente();
        }
        return contador;
    }
 
    /**
     * Mira quién está al frente sin quitarlo de la fila.
     */
    public T consultarInicio() {
        return (estaVacia()) ? null : inicioPtr.getValor();
    }
 
    /**
     * Devuelve todos los elementos como texto formateado, del inicio al final
     * (en orden FIFO). Útil para pintar directamente en un JTextArea.
     */
    public String mostrarComoTexto() {
        if (estaVacia()) {
            return "";
        }
        StringBuilder sb = new StringBuilder();
        Nodo<T> actual = inicioPtr;
        while (actual != null) {
            sb.append(" • ").append(actual.getValor()).append("\n");
            actual = actual.getSiguiente();
        }
        return sb.toString();
    }
}

