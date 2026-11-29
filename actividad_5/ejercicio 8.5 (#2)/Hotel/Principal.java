package hotel;

import javax.swing.SwingUtilities;

/** Punto de entrada del programa de ingreso y salida de huéspedes del hotel. */
public class Principal {
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new VentanaPrincipal(new Hotel()).setVisible(true));
    }
}
