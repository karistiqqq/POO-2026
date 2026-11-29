package nomina;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

/** Ventana con el formulario para ingresar los datos de un empleado. */
public class VentanaAgregarEmpleado extends JFrame implements ActionListener {
    private final ListaEmpleados lista;

    private final JTextField txtNombre = new JTextField(15);
    private final JTextField txtApellidos = new JTextField(15);
    private final JList<TipoCargo> listaCargo = new JList<>(TipoCargo.values());
    private final JRadioButton rbMasculino = new JRadioButton("Masculino", true);
    private final JRadioButton rbFemenino = new JRadioButton("Femenino");
    private final JTextField txtSalarioDia = new JTextField(15);
    private final JSpinner spDias = new JSpinner(new SpinnerNumberModel(30, 1, 31, 1));
    private final JTextField txtOtrosIngresos = new JTextField(15);
    private final JTextField txtPagosSalud = new JTextField(15);
    private final JTextField txtPensiones = new JTextField(15);
    private final JButton btnAgregar = new JButton("Agregar");
    private final JButton btnLimpiar = new JButton("Limpiar");

    public VentanaAgregarEmpleado(ListaEmpleados lista) {
        this.lista = lista;
        setTitle("Agregar empleado");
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

        listaCargo.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        listaCargo.setSelectedIndex(0);
        listaCargo.setVisibleRowCount(3);

        ButtonGroup grupo = new ButtonGroup();
        grupo.add(rbMasculino);
        grupo.add(rbFemenino);
        JPanel panelGenero = new JPanel(new FlowLayout(FlowLayout.LEFT, 0, 0));
        panelGenero.add(rbMasculino);
        panelGenero.add(rbFemenino);

        agregarFila(panel, gbc, 0, "Nombre:", txtNombre);
        agregarFila(panel, gbc, 1, "Apellidos:", txtApellidos);
        agregarFila(panel, gbc, 2, "Cargo:", new JScrollPane(listaCargo));
        agregarFila(panel, gbc, 3, "Género:", panelGenero);
        agregarFila(panel, gbc, 4, "Salario por día:", txtSalarioDia);
        agregarFila(panel, gbc, 5, "Días trabajados al mes:", spDias);
        agregarFila(panel, gbc, 6, "Otros ingresos:", txtOtrosIngresos);
        agregarFila(panel, gbc, 7, "Pagos por salud:", txtPagosSalud);
        agregarFila(panel, gbc, 8, "Aporte pensiones:", txtPensiones);

        JPanel botones = new JPanel(new FlowLayout(FlowLayout.CENTER, 10, 0));
        botones.add(btnAgregar);
        botones.add(btnLimpiar);
        gbc.gridx = 0;
        gbc.gridy = 9;
        gbc.gridwidth = 2;
        gbc.insets = new Insets(12, 4, 0, 4);
        panel.add(botones, gbc);

        btnAgregar.addActionListener(this);
        btnLimpiar.addActionListener(this);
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
        if (e.getSource() == btnAgregar) {
            agregarEmpleado();
        } else if (e.getSource() == btnLimpiar) {
            limpiarCampos();
        }
    }

    private void agregarEmpleado() {
        String nombre = txtNombre.getText().trim();
        String apellidos = txtApellidos.getText().trim();
        if (nombre.isEmpty() || apellidos.isEmpty()) {
            JOptionPane.showMessageDialog(this, "El nombre y los apellidos son obligatorios.",
                    "Datos incompletos", JOptionPane.WARNING_MESSAGE);
            return;
        }
        try {
            double salarioDia = leerNumero(txtSalarioDia);
            double otros = leerNumero(txtOtrosIngresos);
            double salud = leerNumero(txtPagosSalud);
            double pensiones = leerNumero(txtPensiones);
            int dias = (Integer) spDias.getValue();
            TipoCargo cargo = listaCargo.getSelectedValue();
            TipoGenero genero = rbMasculino.isSelected() ? TipoGenero.MASCULINO : TipoGenero.FEMENINO;

            lista.agregar(new Empleado(nombre, apellidos, cargo, genero,
                    salarioDia, dias, otros, salud, pensiones));
            JOptionPane.showMessageDialog(this, "El empleado ha sido agregado.",
                    "Mensaje", JOptionPane.INFORMATION_MESSAGE);
            limpiarCampos();
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this,
                    "Revise los campos numéricos: use solo números (el decimal con punto) y no los deje vacíos.",
                    "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    /** Convierte el texto del campo a número; lanza NumberFormatException si es inválido o negativo. */
    private double leerNumero(JTextField campo) {
        double valor = Double.parseDouble(campo.getText().trim());
        if (valor < 0) {
            throw new NumberFormatException("Valor negativo");
        }
        return valor;
    }

    private void limpiarCampos() {
        txtNombre.setText("");
        txtApellidos.setText("");
        listaCargo.setSelectedIndex(0);
        rbMasculino.setSelected(true);
        txtSalarioDia.setText("");
        spDias.setValue(30);
        txtOtrosIngresos.setText("");
        txtPagosSalud.setText("");
        txtPensiones.setText("");
        txtNombre.requestFocus();
    }
}
