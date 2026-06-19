package TDAS;

import java.util.ArrayList;
import java.util.List;
import MODEL.OrdenPago;
import INFRAESTRUCTURE.AppException;
import LOGS.Logger;

public class ColaPagos {

    private Nodo<OrdenPago> frente;
    private Nodo<OrdenPago> fin;
    private int tamanio;
    private Logger logger = Logger.getInstance();

    public ColaPagos() {
        this.frente = null;
        this.fin = null;
        this.tamanio = 0;
    }

    public boolean isEmpty() {
        return frente == null;
    }


    // Agregar al final de la cola antes de hacer el push 
    // para evitar agreagr un pago nulo
    public void enqueue(OrdenPago orden) {
        if (orden == null)
            throw new AppException("ERR-COLA-001", 
                "La orden de pago no puede ser nula");

        Nodo<OrdenPago> nuevo = new Nodo<>(orden);
        if (isEmpty()) {
            frente = nuevo;
        } else {
            fin.setSiguiente(nuevo);
        }
        fin = nuevo; // el nuevo nodo ahora es el final 
        tamanio++;

        logger.info("Pago agregado a la cola → ID:" + orden.getId()"");
                +  | "Paciente: " + orden.getPaciente().getNombre()
                +  | "Monto:$" + orden.getMonto());
    }

    // eliminar del frente de la cola antes de hacer pop
    public OrdenPago dequeue() {
        if (isEmpty())
            throw new AppException("ERR-COLA-002", 
                "La cola de pagos está vacía");

        OrdenPago orden = frente.getValor();
        frente = frente.getSiguiente();  // avanza al siguiente nodo
        
        if (frente == null) {
            fin = null; // Si se vació, el fin también es nulo
        }
        tamanio--;

        Logger.info("Pago procesado de la cola", "");
        return orden;
    }

    // lostar todas las ordenes de pago 
    public List<OrdenPago> listarTodos() {
        List<OrdenPago> lista = new ArrayList<>();
        Nodo<OrdenPago> actual = frente;

        while (actual != null) {
            lista.add(actual.getValor());
            actual = actual.getSiguiente();
        }
        return lista;  
    }

    public int getTamanio() {
        return tamanio;
    }
}

 