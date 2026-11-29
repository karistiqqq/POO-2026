package nomina;

import javax.swing.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.io.File;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;

/** Ventana principal con la barra de menú de la aplicación. */
public class VentanaPrincipal extends JFrame implements ActionListener {
    private final ListaEmpleados empleados = new ListaEmpleados();
    private final JMenuItem itemAgregar = new JMenuItem("Agregar empleado");
    private final JMenuItem itemCalcular = new JMenuItem("Calcular nómina");
    private final JMenuItem itemGuardar = new JMenuItem("Guardar archivo");

    public VentanaPrincipal() {
        setTitle("Nómina");
        setSize(300, 200);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setResizable(false);

        JMenu menu = new JMenu("Menú");
        menu.add(itemAgregar);
        menu.add(itemCalcular);
        menu.addSeparator();
        menu.add(itemGuardar);
        JMenuBar barra = new JMenuBar();
        barra.add(menu);
        setJMenuBar(barra);

        itemAgregar.addActionListener(this);
        itemCalcular.addActionListener(this);
        itemGuardar.addActionListener(this);

        JLabel texto = new JLabel("Use el menú para gestionar la nómina", SwingConstants.CENTER);
        add(texto);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        Object origen = e.getSource();
        if (origen == itemAgregar) {
            new VentanaAgregarEmpleado(empleados).setVisible(true);
        } else if (origen == itemCalcular) {
            new VentanaNomina(empleados).setVisible(true);
        } else if (origen == itemGuardar) {
            guardarArchivo();
        }
    }

    private void guardarArchivo() {
        if (empleados.cantidad() == 0) {
            JOptionPane.showMessageDialog(this, "Aún no hay empleados para guardar.",
                    "Sin datos", JOptionPane.WARNING_MESSAGE);
            return;
        }
        JFileChooser selector = new JFileChooser();
        selector.setDialogTitle("Seleccione la carpeta donde guardar Nómina.txt");
        selector.setFileSelectionMode(JFileChooser.DIRECTORIES_ONLY);
        if (selector.showOpenDialog(this) != JFileChooser.APPROVE_OPTION) {
            return;
        }
        File archivo = new File(selector.getSelectedFile(), "Nómina.txt");
        try {
            Files.write(archivo.toPath(), empleados.aTexto().getBytes(StandardCharsets.UTF_8));
            JOptionPane.showMessageDialog(this, "Archivo creado en:\n" + archivo.getAbsolutePath(),
                    "Mensaje", JOptionPane.INFORMATION_MESSAGE);
        } catch (IOException ex) {
            JOptionPane.showMessageDialog(this, "No se pudo guardar el archivo:\n" + ex.getMessage(),
                    "Error", JOptionPane.ERROR_MESSAGE);
        }
    }
}
