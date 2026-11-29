package nomina;

import javax.swing.SwingUtilities;

/** Punto de entrada del programa. */
public class Principal {
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new VentanaPrincipal().setVisible(true));
    }
}
