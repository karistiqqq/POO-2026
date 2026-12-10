package aves;

import javax.swing.JOptionPane;
import javax.swing.SwingUtilities;
import java.io.File;
import java.io.IOException;

/** Punto de entrada del clasificador de aves. Los datos se guardan en la carpeta "datos". */
public class Principal {
    public static void main(String[] args) {
        File carpetaDatos = new File("datos");
        RepositorioAves repositorio = new RepositorioAves(new File(carpetaDatos, "aves.txt"));
        AlmacenImagenes almacen = new AlmacenImagenes(new File(carpetaDatos, "imagenes"));
        try {
            CatalogoAves catalogo = new CatalogoAves(repositorio, almacen);
            SwingUtilities.invokeLater(() -> new VentanaPrincipal(catalogo).setVisible(true));
        } catch (IOException e) {
            JOptionPane.showMessageDialog(null, "No se pudo leer el archivo de aves:\n" + e.getMessage(),
                    "Error", JOptionPane.ERROR_MESSAGE);
        }
    }
