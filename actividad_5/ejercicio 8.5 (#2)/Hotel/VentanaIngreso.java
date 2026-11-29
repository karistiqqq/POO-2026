package hotel;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.time.LocalDate;
import java.time.format.DateTimeParseException;

/** Ventana para registrar los datos del huésped que ocupará una habitación. */
public class VentanaIngreso extends JFrame implements ActionListener {
    private final Hotel hotel;
    private final int numeroHabitacion;

    private final JTextField txtFechaIngreso = new JTextField(LocalDate.now().toString(), 12);
    private final JTextField txtNombres = new JTextField(12);
    private final JTextField txtApellidos = new JTextField(12);
    private final JTextField txtDocumento = new JTextField(12);
    private final JButton btnAceptar = new JButton("Aceptar");
    private final JButton btnCancelar = new JButton("Cancelar");

    public VentanaIngreso(Hotel hotel, int numeroHabitacion) {
        this.hotel = hotel;
        this.numeroHabitacion = numeroHabitacion;
        setTitle("Ingreso");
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
        gbc.gridy = 0;
        gbc.gridwidth = 2;
        panel.add(new JLabel("Habitación: " + numeroHabitacion), gbc);

        agregarFila(panel, gbc, 1, "Fecha de ingreso (aaaa-mm-dd):", txtFechaIngreso);
        agregarFila(panel, gbc, 2, "Nombres:", txtNombres);
        agregarFila(panel, gbc, 3, "Apellidos:", txtApellidos);
        agregarFila(panel, gbc, 4, "Doc. identidad:", txtDocumento);

        JPanel botones = new JPanel(new FlowLayout(FlowLayout.CENTER, 10, 0));
        botones.add(btnAceptar);
        botones.add(btnCancelar);
        gbc.gridx = 0;
        gbc.gridy = 5;
        gbc.gridwidth = 2;
        gbc.insets = new Insets(12, 4, 0, 4);
        panel.add(botones, gbc);

        btnAceptar.addActionListener(this);
        btnCancelar.addActionListener(this);
        setContentPane(panel);
    }

    private void agregarFila(JPanel panel, GridBagConstraints gbc, int fila, String texto, JComponent campo) {
        gbc.gridy = fila;
        gbc.gridwidth = 1;
        gbc.gridx = 0;
        panel.add(new JLabel(texto), gbc);
        gbc.gridx = 1;
        panel.add(campo, gbc);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == btnAceptar) {
            registrarIngreso();
        } else if (e.getSource() == btnCancelar) {
            dispose();
        }
    }

    private void registrarIngreso() {
        String nombres = txtNombres.getText().trim();
        String apellidos = txtApellidos.getText().trim();
        String documento = txtDocumento.getText().trim();

        if (nombres.isEmpty() || apellidos.isEmpty() || documento.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Complete los nombres, los apellidos y el documento.",
                    "Datos incompletos", JOptionPane.WARNING_MESSAGE);
            return;
        }
        if (!documento.matches("\\d+")) {
            JOptionPane.showMessageDialog(this, "El documento de identidad debe contener solo números.",
                    "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }

        LocalDate fechaIngreso;
        try {
            fechaIngreso = LocalDate.parse(txtFechaIngreso.getText().trim());
        } catch (DateTimeParseException ex) {
            JOptionPane.showMessageDialog(this, "La fecha no está en el formato solicitado (aaaa-mm-dd).",
                    "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }

        try {
            hotel.registrarIngreso(numeroHabitacion, new Huesped(nombres, apellidos, documento, fechaIngreso));
            JOptionPane.showMessageDialog(this, "El huésped ha sido registrado.",
                    "Mensaje", JOptionPane.INFORMATION_MESSAGE);
            dispose();
        } catch (IllegalStateException | IllegalArgumentException ex) {
            JOptionPane.showMessageDialog(this, ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
        }
    }
}
