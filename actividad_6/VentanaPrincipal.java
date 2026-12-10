package aves;

import javax.swing.*;
import javax.swing.filechooser.FileNameExtensionFilter;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.io.File;
import java.io.IOException;
import java.util.List;

/** Ventana con el formulario del clasificador y los botones Create, Read, Update y Delete. */
public class VentanaPrincipal extends JFrame implements ActionListener {
    private static final int ANCHO_VISTA = 220;
    private static final int ALTO_VISTA = 180;
    private static final String TODOS = "Todos los tipos";

    private final CatalogoAves catalogo;

    // Campos del formulario
    private final JTextField txtNombre = new JTextField(18);
    private final JTextField txtCientifico = new JTextField(18);
    private final JComboBox<TipoAve> cmbTipo = new JComboBox<>(TipoAve.values());
    private final JTextArea txtDescripcionTipo = new JTextArea(3, 22);
    private final JButton btnElegirImagen = new JButton("Elegir imagen...");
    private final JLabel lblArchivoImagen = new JLabel("Ninguna imagen elegida");
    private final JLabel lblVistaPrevia = new JLabel("Sin imagen", SwingConstants.CENTER);

    // Botones del CRUD
    private final JButton btnCreate = new JButton("Create");
    private final JButton btnRead = new JButton("Read");
    private final JButton btnUpdate = new JButton("Update");
    private final JButton btnDelete = new JButton("Delete");
    private final JButton btnLimpiar = new JButton("Limpiar");

    // Listado de aves
    private final JComboBox<Object> cmbFiltro = new JComboBox<>();
    private final JLabel lblTotal = new JLabel();
    private final DefaultTableModel modeloTabla =
            new DefaultTableModel(new String[]{"Nombre", "Nombre científico", "Tipo"}, 0) {
                @Override
                public boolean isCellEditable(int fila, int columna) {
                    return false;
                }
            };
    private final JTable tabla = new JTable(modeloTabla);

    private File imagenElegida;   // imagen nueva elegida en el selector (todavía no guardada)
    private Ave aveSeleccionada;  // ave que está cargada en el formulario (para Update y Delete)

    public VentanaPrincipal(CatalogoAves catalogo) {
        this.catalogo = catalogo;
        setTitle("Clasificador de aves");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        construir();
        refrescarTabla();
        pack();
        setLocationRelativeTo(null);
    }

    // ------------------------------------------------------- construcción

    private void construir() {
        JPanel raiz = new JPanel(new BorderLayout(16, 0));
        raiz.setBorder(BorderFactory.createEmptyBorder(12, 12, 12, 12));
        raiz.add(crearFormulario(), BorderLayout.WEST);
        raiz.add(crearListado(), BorderLayout.CENTER);
        setContentPane(raiz);

        btnCreate.addActionListener(this);
        btnRead.addActionListener(this);
        btnUpdate.addActionListener(this);
        btnDelete.addActionListener(this);
        btnLimpiar.addActionListener(this);
        btnElegirImagen.addActionListener(this);

        cmbTipo.addActionListener(e -> mostrarDescripcionTipo());
        cmbFiltro.addActionListener(e -> refrescarTabla());
        tabla.getSelectionModel().addListSelectionListener(e -> {
            if (!e.getValueIsAdjusting()) {
                seleccionarDesdeTabla();
            }
        });
        mostrarDescripcionTipo();
    }

    private JPanel crearFormulario() {
        JPanel panel = new JPanel(new GridBagLayout());
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(4, 4, 4, 4);
        gbc.anchor = GridBagConstraints.WEST;
        gbc.fill = GridBagConstraints.HORIZONTAL;

        agregarFila(panel, gbc, 0, "Nombre:", txtNombre);
        agregarFila(panel, gbc, 1, "Nombre científico:", txtCientifico);
        agregarFila(panel, gbc, 2, "Tipo de ave:", cmbTipo);

        txtDescripcionTipo.setEditable(false);
        txtDescripcionTipo.setFocusable(false);
        txtDescripcionTipo.setLineWrap(true);
        txtDescripcionTipo.setWrapStyleWord(true);
        txtDescripcionTipo.setOpaque(false);
        gbc.gridx = 0;
        gbc.gridy = 3;
        gbc.gridwidth = 2;
        panel.add(txtDescripcionTipo, gbc);

        lblArchivoImagen.setPreferredSize(new Dimension(150, 20));
        JPanel filaImagen = new JPanel(new FlowLayout(FlowLayout.LEFT, 6, 0));
        filaImagen.add(btnElegirImagen);
        filaImagen.add(lblArchivoImagen);
        gbc.gridy = 4;
        panel.add(filaImagen, gbc);

        lblVistaPrevia.setPreferredSize(new Dimension(ANCHO_VISTA + 20, ALTO_VISTA + 20));
        lblVistaPrevia.setBorder(BorderFactory.createLineBorder(Color.GRAY));
        gbc.gridy = 5;
        panel.add(lblVistaPrevia, gbc);

        btnCreate.setToolTipText("Registrar un ave nueva");
        btnRead.setToolTipText("Buscar un ave por su nombre");
        btnUpdate.setToolTipText("Guardar los cambios del ave cargada");
        btnDelete.setToolTipText("Eliminar el ave cargada");
        JPanel botones = new JPanel(new GridLayout(2, 3, 6, 6));
        botones.add(btnCreate);
        botones.add(btnRead);
        botones.add(btnUpdate);
        botones.add(btnDelete);
        botones.add(btnLimpiar);
        gbc.gridy = 6;
        gbc.insets = new Insets(12, 4, 4, 4);
        panel.add(botones, gbc);
        return panel;
    }

    private void agregarFila(JPanel panel, GridBagConstraints gbc, int fila, String texto, JComponent campo) {
        gbc.gridy = fila;
        gbc.gridwidth = 1;
        gbc.gridx = 0;
        panel.add(new JLabel(texto), gbc);
        gbc.gridx = 1;
        panel.add(campo, gbc);
    }

    private JPanel crearListado() {
        JPanel superior = new JPanel(new FlowLayout(FlowLayout.LEFT, 6, 0));
        superior.add(new JLabel("Filtrar por tipo:"));
        cmbFiltro.addItem(TODOS);
        for (TipoAve tipo : TipoAve.values()) {
            cmbFiltro.addItem(tipo);
        }
        superior.add(cmbFiltro);

        tabla.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        JScrollPane scroll = new JScrollPane(tabla);
        scroll.setPreferredSize(new Dimension(460, 360));

        JPanel panel = new JPanel(new BorderLayout(0, 8));
        panel.add(superior, BorderLayout.NORTH);
        panel.add(scroll, BorderLayout.CENTER);
        panel.add(lblTotal, BorderLayout.SOUTH);
        return panel;
    }

    // ------------------------------------------------------------- eventos

    @Override
    public void actionPerformed(ActionEvent e) {
        Object origen = e.getSource();
        if (origen == btnCreate) {
            crear();
        } else if (origen == btnRead) {
            leer();
        } else if (origen == btnUpdate) {
            actualizar();
        } else if (origen == btnDelete) {
            eliminar();
        } else if (origen == btnLimpiar) {
            limpiarFormulario();
        } else if (origen == btnElegirImagen) {
            elegirImagen();
        }
    }

    /** CREATE: registra un ave nueva con los datos del formulario. */
    private void crear() {
        try {
            Ave ave = catalogo.crear(txtNombre.getText(), txtCientifico.getText(),
                    (TipoAve) cmbTipo.getSelectedItem(), imagenElegida);
            refrescarTabla();
            mensaje("Create", "El ave \"" + ave.getNombre() + "\" fue registrada.", JOptionPane.INFORMATION_MESSAGE);
            limpiarFormulario();
        } catch (IllegalArgumentException | IllegalStateException | IOException ex) {
            mostrarError(ex);
        }
    }

    /** READ: busca el ave cuyo nombre está escrito y la muestra en el formulario. */
    private void leer() {
        String nombre = txtNombre.getText().trim();
        if (nombre.isEmpty()) {
            mensaje("Read", "Escriba el nombre del ave que desea buscar.", JOptionPane.WARNING_MESSAGE);
            return;
        }
        Ave ave = catalogo.buscar(nombre);
        if (ave == null) {
            mensaje("Read", "No existe un ave llamada \"" + nombre + "\".", JOptionPane.INFORMATION_MESSAGE);
            return;
        }
        cargarEnFormulario(ave);
        seleccionarFila(ave);
    }

    /** UPDATE: guarda los cambios del ave cargada en el formulario. */
    private void actualizar() {
        if (aveSeleccionada == null) {
            mensaje("Update", "Primero busque un ave (Read) o selecciónela en la tabla.", JOptionPane.WARNING_MESSAGE);
            return;
        }
        try {
            Ave ave = catalogo.actualizar(aveSeleccionada.getNombre(), txtNombre.getText(), txtCientifico.getText(),
                    (TipoAve) cmbTipo.getSelectedItem(), imagenElegida);
            refrescarTabla();
            cargarEnFormulario(ave);
            seleccionarFila(ave);
            mensaje("Update", "El ave \"" + ave.getNombre() + "\" fue actualizada.", JOptionPane.INFORMATION_MESSAGE);
        } catch (IllegalArgumentException | IllegalStateException | IOException ex) {
            mostrarError(ex);
        }
    }

    /** DELETE: elimina el ave cargada en el formulario, previa confirmación. */
    private void eliminar() {
        if (aveSeleccionada == null) {
            mensaje("Delete", "Primero busque un ave (Read) o selecciónela en la tabla.", JOptionPane.WARNING_MESSAGE);
            return;
        }
        int respuesta = JOptionPane.showConfirmDialog(this,
                "¿Desea eliminar el ave \"" + aveSeleccionada.getNombre() + "\"?",
                "Delete", JOptionPane.YES_NO_OPTION, JOptionPane.QUESTION_MESSAGE);
        if (respuesta != JOptionPane.YES_OPTION) {
            return;
        }
        try {
            catalogo.eliminar(aveSeleccionada.getNombre());
            refrescarTabla();
            limpiarFormulario();
            mensaje("Delete", "El ave fue eliminada.", JOptionPane.INFORMATION_MESSAGE);
        } catch (IllegalStateException | IOException ex) {
            mostrarError(ex);
        }
    }

    private void elegirImagen() {
        JFileChooser selector = new JFileChooser();
        selector.setDialogTitle("Seleccione la imagen del ave");
        selector.setFileFilter(new FileNameExtensionFilter("Imágenes (jpg, png, gif)", "jpg", "jpeg", "png", "gif"));
        if (selector.showOpenDialog(this) != JFileChooser.APPROVE_OPTION) {
            return;
        }
        File archivo = selector.getSelectedFile();
        ImageIcon vista = catalogo.miniatura(archivo, ANCHO_VISTA, ALTO_VISTA);
        if (vista == null) {
            mensaje("Imagen", "El archivo seleccionado no es una imagen válida.", JOptionPane.ERROR_MESSAGE);
            return;
        }
        imagenElegida = archivo;
        lblArchivoImagen.setText(archivo.getName());
        lblArchivoImagen.setToolTipText(archivo.getAbsolutePath());
        mostrarVistaPrevia(vista);
    }

    // ----------------------------------------------------------- utilidades

    private void cargarEnFormulario(Ave ave) {
        aveSeleccionada = ave;
        imagenElegida = null;
        txtNombre.setText(ave.getNombre());
        txtCientifico.setText(ave.getNombreCientifico());
        cmbTipo.setSelectedItem(ave.getTipo());
        lblArchivoImagen.setText(ave.getRutaImagen().isEmpty() ? "Sin imagen guardada" : "Imagen guardada");
        lblArchivoImagen.setToolTipText(null);
        mostrarVistaPrevia(catalogo.imagenDe(ave, ANCHO_VISTA, ALTO_VISTA));
    }

    private void limpiarFormulario() {
        aveSeleccionada = null;
        imagenElegida = null;
        txtNombre.setText("");
        txtCientifico.setText("");
        cmbTipo.setSelectedIndex(0);
        lblArchivoImagen.setText("Ninguna imagen elegida");
        lblArchivoImagen.setToolTipText(null);
        mostrarVistaPrevia(null);
        tabla.clearSelection();
        txtNombre.requestFocus();
    }

    private void mostrarVistaPrevia(ImageIcon icono) {
        lblVistaPrevia.setIcon(icono);
        lblVistaPrevia.setText(icono == null ? "Sin imagen" : "");
    }

    private void mostrarDescripcionTipo() {
        TipoAve tipo = (TipoAve) cmbTipo.getSelectedItem();
        txtDescripcionTipo.setText(tipo == null ? "" : tipo.getDescripcion());
    }

    private void refrescarTabla() {
        modeloTabla.setRowCount(0);
        Object filtro = cmbFiltro.getSelectedItem();
        List<Ave> aves = filtro instanceof TipoAve ? catalogo.listarPorTipo((TipoAve) filtro) : catalogo.listar();
        for (Ave ave : aves) {
            modeloTabla.addRow(new Object[]{ave.getNombre(), ave.getNombreCientifico(), ave.getTipo()});
        }
        lblTotal.setText("Aves mostradas: " + aves.size());
    }

    private void seleccionarDesdeTabla() {
        int fila = tabla.getSelectedRow();
        if (fila < 0) {
            return;
        }
        Ave ave = catalogo.buscar((String) modeloTabla.getValueAt(fila, 0));
        if (ave != null) {
            cargarEnFormulario(ave);
        }
    }

    private void seleccionarFila(Ave ave) {
        for (int i = 0; i < modeloTabla.getRowCount(); i++) {
            if (ave.getNombre().equals(modeloTabla.getValueAt(i, 0))) {
                tabla.setRowSelectionInterval(i, i);
                return;
            }
        }
    }

    private void mostrarError(Exception ex) {
        if (ex instanceof IOException) {
            mensaje("Error", "No se pudo acceder a los archivos: " + ex.getMessage(), JOptionPane.ERROR_MESSAGE);
        } else {
            mensaje("Aviso", ex.getMessage(), JOptionPane.WARNING_MESSAGE);
        }
    }

    private void mensaje(String titulo, String texto, int tipo) {
        JOptionPane.showMessageDialog(this, texto, titulo, tipo);
    }
}
