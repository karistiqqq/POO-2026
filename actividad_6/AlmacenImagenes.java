package aves;

import javax.imageio.ImageIO;
import javax.swing.ImageIcon;
import java.awt.Image;
import java.awt.image.BufferedImage;
import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.StandardCopyOption;
import java.text.Normalizer;
import java.util.Locale;

/** Guarda una copia de las imágenes de las aves en una carpeta del programa y genera sus miniaturas. */
public class AlmacenImagenes {
    private final File carpeta;

    public AlmacenImagenes(File carpeta) {
        this.carpeta = carpeta;
    }

    /** Copia la imagen a la carpeta del programa y devuelve el nombre del archivo guardado. */
    public String guardar(File origen, String nombreAve) throws IOException {
        carpeta.mkdirs();
        String nombreArchivo = sinTildes(nombreAve) + "_" + System.currentTimeMillis() + extension(origen.getName());
        Files.copy(origen.toPath(), new File(carpeta, nombreArchivo).toPath(), StandardCopyOption.REPLACE_EXISTING);
        return nombreArchivo;
    }

    /** Borra una imagen guardada (si existe). */
    public void eliminar(String nombreArchivo) {
        if (nombreArchivo != null && !nombreArchivo.isEmpty()) {
            new File(carpeta, nombreArchivo).delete();
        }
    }

    /** Devuelve la imagen ajustada al tamaño pedido, o null si el archivo no es una imagen válida. */
    public ImageIcon miniatura(File archivo, int ancho, int alto) {
        try {
            BufferedImage original = ImageIO.read(archivo);
            if (original == null) {
                return null;
            }
            double escala = Math.min((double) ancho / original.getWidth(), (double) alto / original.getHeight());
            int nuevoAncho = Math.max(1, (int) Math.round(original.getWidth() * escala));
            int nuevoAlto = Math.max(1, (int) Math.round(original.getHeight() * escala));
            return new ImageIcon(original.getScaledInstance(nuevoAncho, nuevoAlto, Image.SCALE_SMOOTH));
        } catch (IOException e) {
            return null;
        }
    }

    /** Miniatura de una imagen ya guardada; null si el ave no tiene imagen o el archivo ya no existe. */
    public ImageIcon miniaturaGuardada(String nombreArchivo, int ancho, int alto) {
        if (nombreArchivo == null || nombreArchivo.isEmpty()) {
            return null;
        }
        File archivo = new File(carpeta, nombreArchivo);
        return archivo.exists() ? miniatura(archivo, ancho, alto) : null;
    }

    private String extension(String nombre) {
        int punto = nombre.lastIndexOf('.');
        return punto >= 0 ? nombre.substring(punto).toLowerCase(Locale.ROOT) : "";
    }

    private String sinTildes(String texto) {
        String base = Normalizer.normalize(texto, Normalizer.Form.NFD).replaceAll("\\p{M}", "");
        String limpio = base.toLowerCase(Locale.ROOT).replaceAll("[^a-z0-9]+", "_").replaceAll("^_+|_+$", "");
        return limpio.isEmpty() ? "ave" : limpio;
    }
}
