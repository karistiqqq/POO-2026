package hotel;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

/** Muestra las diez habitaciones con su disponibilidad y permite elegir una para ocupar. */
public class VentanaHabitaciones extends JFrame implements ActionListener {
    private final Hotel hotel;
    private final JSpinner spHabitacion =
            new JSpinner(new SpinnerNumberModel(1, 1, Hotel.TOTAL_HABITACIONES, 1));
    private final JButton btnAceptar = new JButton("Aceptar");

    public VentanaHabitaciones(Hotel hotel) {
        this.hotel = hotel;
        setTitle("Habitaciones");
        construir();
        pack();
        setLocationRelativeTo(null);
        setResizable(false);
    }

    private void construir() {
        JPanel cuadricula = new JPanel(new GridLayout(2, 5, 10, 10));
        for (Habitacion h : hotel.getHabitaciones()) {
            cuadricula.add(crearTarjeta(h));
        }

        JPanel inferior = new JPanel(new FlowLayout(FlowLayout.CENTER, 10, 5));
        inferior.add(new JLabel("Habitación a reservar:"));
        inferior.add(spHabitacion);
        inferior.add(btnAceptar);
        btnAceptar.addActionListener(this);

        JPanel raiz = new JPanel(new BorderLayout(0, 12));
        raiz.setBorder(BorderFactory.createEmptyBorder(12, 12, 12, 12));
        raiz.add(cuadricula, BorderLayout.CENTER);
        raiz.add(inferior, BorderLayout.SOUTH);
        setContentPane(raiz);
    }

    private JPanel crearTarjeta(Habitacion h) {
        JPanel tarjeta = new JPanel(new GridLayout(3, 1, 0, 4));
        tarjeta.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(Color.GRAY),
                BorderFactory.createEmptyBorder(8, 12, 8, 12)));

        JLabel titulo = new JLabel("Habitación " + h.getNumero(), SwingConstants.CENTER);
        JLabel estado = new JLabel(h.isDisponible() ? "Disponible" : "No disponible", SwingConstants.CENTER);
        estado.setForeground(h.isDisponible() ? new Color(0, 128, 0) : new Color(190, 0, 0));
        JLabel precio = new JLabel(Formato.dinero(h.getPrecioDia()) + " / día", SwingConstants.CENTER);

        tarjeta.add(titulo);
        tarjeta.add(estado);
        tarjeta.add(precio);
        return tarjeta;
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == btnAceptar) {
            int numero = (Integer) spHabitacion.getValue();
            if (hotel.estaOcupada(numero)) {
                JOptionPane.showMessageDialog(this, "La habitación está ocupada.",
                        "Mensaje", JOptionPane.INFORMATION_MESSAGE);
            } else {
                new VentanaIngreso(hotel, numero).setVisible(true);
                dispose();
            }
        }
    }
}
