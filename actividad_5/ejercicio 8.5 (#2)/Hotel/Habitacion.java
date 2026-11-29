package hotel;

/** Habitación del hotel: puede estar disponible u ocupada por un huésped. */
public class Habitacion {
    private final int numero;
    private final double precioDia;
    private boolean disponible = true;
    private Huesped huesped;

    public Habitacion(int numero, double precioDia) {
        this.numero = numero;
        this.precioDia = precioDia;
    }

    public int getNumero() { return numero; }
    public double getPrecioDia() { return precioDia; }
    public boolean isDisponible() { return disponible; }
    public Huesped getHuesped() { return huesped; }

    /** Marca la habitación como ocupada por el huésped dado. */
    public void ocupar(Huesped huesped) {
        this.huesped = huesped;
        this.disponible = false;
    }

    /** Deja la habitación disponible y sin huésped. */
    public void liberar() {
        this.huesped = null;
        this.disponible = true;
    }

    /** Valor total de la estadía = días de alojamiento * precio por día. */
    public double calcularValorEstadia() {
        if (huesped == null) {
            return 0;
        }
        return huesped.calcularDiasAlojamiento() * precioDia;
    }
}
