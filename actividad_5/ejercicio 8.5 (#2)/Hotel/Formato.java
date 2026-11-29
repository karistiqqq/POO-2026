package hotel;

import java.util.Locale;

/** Utilidades para mostrar valores al usuario. */
public final class Formato {
    private static final Locale COLOMBIA = Locale.forLanguageTag("es-CO");

    private Formato() {
    }

    /** Devuelve el valor como dinero, por ejemplo "$ 120.000". */
    public static String dinero(double valor) {
        return String.format(COLOMBIA, "$ %,.0f", valor);
    }
}
