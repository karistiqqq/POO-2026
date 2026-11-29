package nomina;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.Locale;

/** Muestra en una tabla los empleados y el total de la nómina. */
public class VentanaNomina extends JFrame {

    public VentanaNomina(ListaEmpleados lista) {
        setTitle("Nómina de empleados");
        setSize(420, 320);
        setLocationRelativeTo(null);

        String[] columnas = {"NOMBRE", "APELLIDOS", "SUELDO"};
        DefaultTableModel modelo = new DefaultTableModel(lista.aMatriz(), columnas) {
            @Override
            public boolean isCellEditable(int fila, int columna) {
                return false;
            }
        };
        JTable tabla = new JTable(modelo);

        JLabel total = new JLabel(String.format(Locale.US, "Total nómina mensual: $ %,.2f",
                lista.calcularTotalNomina()));
        total.setFont(total.getFont().deriveFont(Font.BOLD));
        total.setBorder(BorderFactory.createEmptyBorder(8, 10, 8, 10));

        setLayout(new BorderLayout());
        add(new JLabel("  Lista de empleados:"), BorderLayout.NORTH);
        add(new JScrollPane(tabla), BorderLayout.CENTER);
        add(total, BorderLayout.SOUTH);
    }
}
