package MODEL;


public enum TipoUrgencia {
    BAJA(1),    // prioridad más alta
    LEVE(2),
    MODERADA(3), 
    ALTA(4)  ;     // prioridad más baja

    private final int nivel;

    TipoUrgencia(int nivel) {
        this.nivel = nivel;
    }

    public int getNivel() { return nivel; }
}
