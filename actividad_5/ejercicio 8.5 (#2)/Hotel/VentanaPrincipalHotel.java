package hotel;

import javax.swing.*;
import javax.swing.event.DocumentEvent;
import javax.swing.event.DocumentListener;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.time.LocalDate;
import java.time.format.DateTimeParseException;

/** Ventana para registrar la salida de un huésped y calcular su pago según los días de alojamiento. */
public class VentanaSalida extends JFrame implements ActionListener {
    private final Hotel hotel;
    private final int numeroHabitacion;
    private final Habitacion habitacion;

    private final JTextField txtFechaSalida = new JTextField(LocalDate.now().toString(), 10);
    private final JLabel lblDias = new JLabel("Cantidad de días: -");
    private final JLabel lblTotal = new JLabel("Total: -");
    private final JButton btnCalcular = new JButton("Calcular");
    private final JButton btnRegistrar = new JButton("Registrar salida");

    public VentanaSalida(Hotel hotel, int numeroHabitacion) {
        this.hotel = hotel;
        this.numeroHabitacion = numeroHabitacion;
        this.habitacion = hotel.buscarHabitacion(numeroHabitacion);
        setTitle("Salida huéspedes");
        construir();
        pack();
        setLocationRelativeTo(null);
        setResizable(false);
    }

    private void construir() {
        JPanel panel = new JPanel(new GridBagLayout());
        panel.setBorder(BorderFactory.createEmptyBorder(12, 12, 12, 12));
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(4, 4, 4, 4);
        gbc.anchor = GridBagConstraints.WEST;
        gbc.fill = GridBagConstraints.HORIZONTAL;
        gbc.gridx = 0;

        String ingreso = habitacion.getHuesped().getFechaIngreso().toString();
        String huesped = habitacion.getHuesped().getNombres() + " " + habitacion.getHuesped().getApellidos();

        agregar(panel, gbc, 0, new JLabel("Habitación: " + numeroHabitacion));
        agregar(panel, gbc, 1, new JLabel("Huésped: " + huesped));
        agregar(panel, gbc, 2, new JLabel("Fecha de ingreso: " + ingreso));
        agregar(panel, gbc, 3, new JLabel("Fecha de salida (aaaa-mm-dd):"));
        agregar(panel, gbc, 4, txtFechaSalida);
        agregar(panel, gbc, 5, btnCalcular);
        agregar(panel, gbc, 6, lblDias);
        agregar(panel, gbc, 7, lblTotal);
        agregar(panel, gbc, 8, btnRegistrar);

        btnRegistrar.setEnabled(false);
        btnCalcular.addActionListener(this);
        btnRegistrar.addActionListener(this);

        txtFechaSalida.getDocument().addDocumentListener(new DocumentListener() {
            @Override public void insertUpdate(DocumentEvent e) { invalidarCalculo(); }
            @Override public void removeUpdate(DocumentEvent e) { invalidarCalculo(); }
            @Override public void changedUpdate(DocumentEvent e) { invalidarCalculo(); }
        });

        setContentPane(panel);
    }

    private void agregar(JPanel panel, GridBagConstraints gbc, int fila, JComponent componente) {
        gbc.gridy = fila;
        panel.add(componente, gbc);
    }

    /** Si la fecha cambia después de calcular, hay que volver a calcular antes de registrar. */
    private void invalidarCalculo() {
        btnRegistrar.setEnabled(false);
        lblDias.setText("Cantidad de días: -");
        lblTotal.setText("Total: -");
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == btnCalcular) {
            calcular();
        } else if (e.getSource() == btnRegistrar) {
            hotel.registrarSalida(numeroHabitacion);
            JOptionPane.showMessageDialog(this, "Se ha registrado la salida del huésped.",
                    "Mensaje", JOptionPane.INFORMATION_MESSAGE);
            dispose();
        }
    }

    private void calcular() {
        try {
            LocalDate salida = LocalDate.parse(txtFechaSalida.getText().trim());
            Huesped huesped = habitacion.getHuesped();
            if (!salida.isAfter(huesped.getFechaIngreso())) {
                JOptionPane.showMessageDialog(this, "La fecha de salida debe ser posterior a la de ingreso.",
                        "Mensaje", JOptionPane.ERROR_MESSAGE);
                invalidarCalculo();
                return;
            }
            huesped.setFechaSalida(salida);
            lblDias.setText("Cantidad de días: " + huesped.calcularDiasAlojamiento());
            lblTotal.setText("Total: " + Formato.dinero(habitacion.calcularValorEstadia()));
            btnRegistrar.setEnabled(true);
        } catch (DateTimeParseException ex) {
            JOptionPane.showMessageDialog(this, "La fecha no está en el formato solicitado (aaaa-mm-dd).",
                    "Mensaje", JOptionPane.ERROR_MESSAGE);
            invalidarCalculo();
        }
    }
}
