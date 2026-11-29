package hotel;

import javax.swing.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

/** Ventana principal: menú para consultar habitaciones y registrar salidas. */
public class VentanaPrincipal extends JFrame implements ActionListener {
    private final Hotel hotel;
    private final JMenuItem itemConsultar = new JMenuItem("Consultar habitaciones");
    private final JMenuItem itemSalida = new JMenuItem("Salida de huéspedes");

    public VentanaPrincipal(Hotel hotel) {
        this.hotel = hotel;
        setTitle("Hotel");
        setSize(300, 200);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setResizable(false);

        JMenu menu = new JMenu("Menú");
        menu.add(itemConsultar);
        menu.add(itemSalida);
        JMenuBar barra = new JMenuBar();
        barra.add(menu);
        setJMenuBar(barra);

        itemConsultar.addActionListener(this);
        itemSalida.addActionListener(this);

        add(new JLabel("Use el menú para gestionar el hotel", SwingConstants.CENTER));
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == itemConsultar) {
            new VentanaHabitaciones(hotel).setVisible(true);
        } else if (e.getSource() == itemSalida) {
            pedirSalida();
        }
    }

    /** Solicita el número de habitación y abre la ventana de salida si está ocupada. */
    private void pedirSalida() {
        String texto = JOptionPane.showInputDialog(this, "Ingrese el número de habitación",
                "Salida de huéspedes", JOptionPane.QUESTION_MESSAGE);
        if (texto == null) {
            return;
        }
        try {
            int numero = Integer.parseInt(texto.trim());
            if (numero < 1 || numero > Hotel.TOTAL_HABITACIONES) {
                JOptionPane.showMessageDialog(this,
                        "El número de habitación debe estar entre 1 y " + Hotel.TOTAL_HABITACIONES + ".",
                        "Mensaje", JOptionPane.WARNING_MESSAGE);
            } else if (!hotel.estaOcupada(numero)) {
                JOptionPane.showMessageDialog(this, "La habitación ingresada no ha sido ocupada.",
                        "Mensaje", JOptionPane.INFORMATION_MESSAGE);
            } else {
                new VentanaSalida(hotel, numero).setVisible(true);
            }
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "Ingrese un número de habitación válido.",
                    "Error", JOptionPane.ERROR_MESSAGE);
        }
    }
}
