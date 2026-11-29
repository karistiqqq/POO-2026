package nomina;

/** Género de un empleado. */
public enum TipoGenero {
    MASCULINO("Masculino"),
    FEMENINO("Femenino");

    private final String etiqueta;

    TipoGenero(String etiqueta) {
        this.etiqueta = etiqueta;
    }

    @Override
    public String toString() {
        return etiqueta;
    }
}
