package hotel;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/** Hotel con diez habitaciones que se ocupan y liberan en fechas determinadas. */
public class Hotel {
    public static final int TOTAL_HABITACIONES = 10;

    private final List<Habitacion> habitaciones = new ArrayList<>();

    /** Crea las habitaciones 1 a 5 a $120.000 y las 6 a 10 a $160.000 por día. */
    public Hotel() {
        for (int numero = 1; numero <= TOTAL_HABITACIONES; numero++) {
            double precio = numero <= 5 ? 120000 : 160000;
            habitaciones.add(new Habitacion(numero, precio));
        }
    }

    public List<Habitacion> getHabitaciones() {
        return Collections.unmodifiableList(habitaciones);
    }

    /** Busca una habitación por su número; devuelve null si no existe. */
    public Habitacion buscarHabitacion(int numero) {
        for (Habitacion h : habitaciones) {
            if (h.getNumero() == numero) {
                return h;
            }
        }
        return null;
    }

    public boolean estaOcupada(int numero) {
        Habitacion h = buscarHabitacion(numero);
        return h != null && !h.isDisponible();
    }

    public void registrarIngreso(int numero, Huesped huesped) {
        Habitacion h = buscarHabitacion(numero);
        if (h == null) {
            throw new IllegalArgumentException("La habitación " + numero + " no existe.");
        }
        if (!h.isDisponible()) {
            throw new IllegalStateException("La habitación " + numero + " ya está ocupada.");
        }
        h.ocupar(huesped);
    }

    public void registrarSalida(int numero) {
        Habitacion h = buscarHabitacion(numero);
        if (h == null) {
            throw new IllegalArgumentException("La habitación " + numero + " no existe.");
        }
        h.liberar();
    }
}
