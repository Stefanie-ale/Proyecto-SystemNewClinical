package TDAS;
import java.util.NoSuchElementException;
import MODEL.Paciente;

public class ColaPrioridad {

    public int tamanio;

    public boolean estaVacia() {
        return frente == null;
    }

    private Nodo<Paciente> frente;

    public void insertarConPrioridad(Paciente paciente) {
        Nodo<Paciente> nuevo = new Nodo<>(paciente);
        tamanio++;

        if (estaVacia() || paciente.getPrioridad() > frente.getValor().getPrioridad()) {
            nuevo.setSiguiente(frente);
            frente = nuevo;
        } else {
            Nodo<Paciente> actual = frente;
            while (actual.getSiguiente() != null && 
                   actual.getSiguiente().getValor().getPrioridad() >= paciente.getPrioridad()) {
                actual = actual.getSiguiente();
            }
            nuevo.setSiguiente(actual.getSiguiente());
            actual.setSiguiente(nuevo);
        }
    }
    public Paciente atender() {
        if (estaVacia()) {
            throw new NoSuchElementException("La cola de pacientes está vacía");
        }
        Paciente paciente = frente.getValor();
        frente = frente.getSiguiente();
        return paciente;
    }

    public Paciente verSiguiente() {
        return estaVacia() ? null : frente.getValor();
    }
// metodo para obtener el primer paciente sin eliminarlo de la cola
  public Paciente verPrimero() {
    if (estaVacia()) return null;
    return frente.getValor();
}
// metodo para obtener el tamaño de la cola
    public int getTamanio() {
        return tamanio;
}

}












































