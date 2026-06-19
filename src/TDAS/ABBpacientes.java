package TDAS;

import INFRAESTRUCTURE.AppException;
import LOGS.Logger;
import MODEL.Paciente;
import java.util.ArrayList;
import java.util.List;

public class ABBpacientes {

    private Nodo<Paciente> raiz; 
    private int tamanio;
    private Logger logger = Logger.getInstance();

    public ABBpacientes() {
        this.raiz = null;
        this.tamanio = 0;
    }

    public void insertar(Paciente paciente) {
        if (paciente == null || paciente.getCedula() == null)
            throw new AppException("ERR-ABB-001", "Paciente o cédula nulos");

        // Ahora la recursión se encarga de validar duplicados de forma eficiente
        raiz = insertarRec(raiz, paciente);
        tamanio++;
        Logger.info("Paciente insertado en árbol → cédula: " + paciente.getCedula(), "");    }

    private Nodo<Paciente> insertarRec(Nodo<Paciente> nodo, Paciente paciente) {
        if (nodo == null)
            return new Nodo<>(paciente);

        int cmp = paciente.getCedula().compareTo(nodo.getValor().getCedula());

        if (cmp < 0) {
            nodo.setIzquierdo(insertarRec(nodo.getIzquierdo(), paciente));
        } else if (cmp > 0) {
            nodo.setDerecho(insertarRec(nodo.getDerecho(), paciente));
        } else {
            // Si cmp == 0, significa que la cédula ya existe en el árbol
            throw new AppException("ERR-ABB-002", "Ya existe un paciente con cédula: " + paciente.getCedula());
        }

        return nodo;
    }

    public Paciente buscarPorCedula(String cedula) {
        if (cedula == null) return null;
        Nodo<Paciente> resultado = buscarCedulaRec(raiz, cedula);
        return resultado == null ? null : resultado.getValor();
    }

    private Nodo<Paciente> buscarCedulaRec(Nodo<Paciente> nodo, String cedula) {
        if (nodo == null) return null;
        int cmp = cedula.compareTo(nodo.getValor().getCedula());
        if (cmp == 0) return nodo;
        return (cmp < 0) ? buscarCedulaRec(nodo.getIzquierdo(), cedula) 
                         : buscarCedulaRec(nodo.getDerecho(), cedula);
    }

    public void eliminar(String cedula) {
        if (buscarPorCedula(cedula) == null)
            throw new AppException("ERR-ABB-003", "No existe paciente con cédula: " + cedula);

        raiz = eliminarRec(raiz, cedula);
        tamanio--;
        Logger.info("Paciente eliminado del árbol → cédula: " + cedula(), "");
    }

    private Nodo<Paciente> eliminarRec(Nodo<Paciente> nodo, String cedula) {
        if (nodo == null) return null;

        int cmp = cedula.compareTo(nodo.getValor().getCedula());

        if (cmp < 0) {
            nodo.setIzquierdo(eliminarRec(nodo.getIzquierdo(), cedula));
        } else if (cmp > 0) {
            nodo.setDerecho(eliminarRec(nodo.getDerecho(), cedula));
        } else {
            // Caso 1 y 2: Un hijo o ninguno
            if (nodo.getIzquierdo() == null) return nodo.getDerecho();
            if (nodo.getDerecho() == null) return nodo.getIzquierdo();

            // Caso 3: Dos hijos, buscar el sucesor en inorden (mínimo del subárbol derecho)
            Nodo<Paciente> sucesor = minimoNodo(nodo.getDerecho());
            nodo.setValor(sucesor.getValor()); 
            nodo.setDerecho(eliminarRec(nodo.getDerecho(), sucesor.getValor().getCedula()));
        }
        return nodo;
    }

    private Nodo<Paciente> minimoNodo(Nodo<Paciente> nodo) {
        while (nodo.getIzquierdo() != null)
            nodo = nodo.getIzquierdo();
        return nodo;
    }

    public List<Paciente> listarTodos() {
        List<Paciente> lista = new ArrayList<>();
        inordenRec(raiz, lista);
        return lista;
    }

    private void inordenRec(Nodo<Paciente> nodo, List<Paciente> lista) {
        if (nodo == null) return;
        inordenRec(nodo.getIzquierdo(), lista);  
        lista.add(nodo.getValor());           
        inordenRec(nodo.getDerecho(), lista);  
    }

    public int getTamanio() {
        return tamanio;
    }
}