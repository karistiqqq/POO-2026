package nomina;

/** Tipo de cargo que puede tener un empleado. */
public enum TipoCargo {
    DIRECTIVO("Directivo"),
    ESTRATEGICO("Estratégico"),
    OPERATIVO("Operativo");

    private final String etiqueta;

    TipoCargo(String etiqueta) {
        this.etiqueta = etiqueta;
    }

    @Override
    public String toString() {
        return etiqueta;
    }
}
