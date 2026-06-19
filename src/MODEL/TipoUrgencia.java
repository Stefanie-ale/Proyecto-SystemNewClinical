package MODEL;


public enum TipoUrgencia {
    EMERGENCIA(1),    // prioridad más alta
    URGENTE(2),
    NORMAL(3), 
    NO_URGENCIA (4)  ;     // prioridad más baja

    private final int nivel;

    TipoUrgencia(int nivel) {
        this.nivel = nivel;
    }

    public int getNivel() { return nivel; }
}
