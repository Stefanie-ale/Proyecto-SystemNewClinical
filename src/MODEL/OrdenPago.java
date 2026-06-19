package MODEL;

public class OrdenPago {

    private static int contador = 1;
    private String id;
    private Paciente paciente;
    private Turno turno;
    private double monto;
    private String estado;
    private String descripcionServicio; // "PENDIENTE", "PAGADO", "CANCELADO"

    public OrdenPago(Paciente paciente, Turno turno, double monto) {
        this.id = "OP-" + contador++;
        this.paciente = paciente;
        this.turno = turno;
        this.monto = monto;
        this.estado = "PENDIENTE";
        this.descripcionServicio = turno.getUrgencia() == TipoUrgencia.EMERGENCIA 
         ? "Atención de Emergencia" : "Consulta " + turno.getDoctor().getEspecialidad();
    }

    // Getters y Setters
    public String getId() { 
        return id;
     }

    public Paciente getPaciente() { 
        return paciente; 
    }

    public void setPaciente(Paciente paciente) {
         this.paciente = paciente;
    }

    public Turno getTurno() { 
        return turno; 
    }
    public void setTurno(Turno turno) { 
        this.turno = turno; 
    }

    public double getMonto() {
         return monto; 
    }
    public void setMonto(double monto) { 
        this.monto = monto; 
    }

    public String getEstado() { 
        return estado;
    }
    public void setEstado(String estado) { 
        this.estado = estado;
    }

    public String getDescripcionServicio() { 
        return descripcionServicio;
    }
    public void setDescripcionServicio(String descripcionServicio) { 
        this.descripcionServicio = descripcionServicio;
    }

    @Override
    public String toString() {
        return "OrdenPago{id='" + id + 
               "', paciente='" + paciente.getNombre() + 
               "', monto=" + monto + 
               "', estado='" + estado + "'}";
    }
}
