package TDAS;
import java.util.ArrayList;
import java.util.List;
import MODEL.OrdenPago;
import INFRAESTRUCTURE.AppException;
import LOGS.Logger;

public class PilasPagos {

    private Nodo<OrdenPago> cima;

    private int tamanio;
    private Logger logger = Logger.getInstance();

    public PilasPagos() {
        this.cima = null;
        this.tamanio = 0;
    }

    public boolean isEmpty() {
        return cima == null;
    }


    public void push(OrdenPago orden) {
        if (orden == null)
            throw new AppException("ERR-PILA-001", 
                "La orden de pago no puede ser nula");

        Nodo<OrdenPago> nuevo = new Nodo<>(orden);
        nuevo.setSiguiente(cima);  
        cima = nuevo;              
        tamanio++;

        logger.info("Pago agregado a la pila → ID: " + orden.getId()
                  + " | Paciente: " + orden.getPaciente().getNombre()
                  + " | Monto: $" + orden.getMonto());
    }

    public OrdenPago pop() {
        if (isEmpty())
            throw new AppException("ERR-PILA-002", 
                "La pila de pagos está vacía");

        OrdenPago orden = cima.getValor();
        cima = cima.getSiguiente();  // baja el tope
        tamanio--;

        logger.info("Pago extraído de la pila → ID: " + orden.getId());
        return orden;
    }

    public List<OrdenPago> listarTodos() {
        List<OrdenPago> lista = new ArrayList<>();
        Nodo<OrdenPago> actual = cima;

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

 