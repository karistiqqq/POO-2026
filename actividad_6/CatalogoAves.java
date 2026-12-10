package aves;

import javax.swing.ImageIcon;
import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/** Lógica del clasificador: operaciones Create, Read, Update y Delete sobre las aves. */
public class CatalogoAves {
    private final RepositorioAves repositorio;
    private final AlmacenImagenes imagenes;
    private final List<Ave> aves;

    public CatalogoAves(RepositorioAves repositorio, AlmacenImagenes imagenes) throws IOException {
        this.repositorio = repositorio;
        this.imagenes = imagenes;
        this.aves = repositorio.leerTodas();
    }

    // ---------------------------------------------------------------- CREATE

    /**
     * Registra un ave nueva.
     * @throws IllegalArgumentException si los datos no son válidos
     * @throws IllegalStateException    si ya existe un ave con ese nombre
     */
    public Ave crear(String nombre, String cientifico, TipoAve tipo, File imagenOrigen) throws IOException {
        new Ave(nombre, cientifico, tipo, ""); // valida los datos antes de tocar archivos
        if (indiceDe(nombre) >= 0) {
            throw new IllegalStateException("Ya existe un ave llamada \"" + nombre.trim() + "\".");
        }
        String archivoImagen = imagenOrigen == null ? "" : imagenes.guardar(imagenOrigen, nombre);
        Ave ave = new Ave(nombre, cientifico, tipo, archivoImagen);
        aves.add(ave);
        try {
            repositorio.escribirTodas(aves);
        } catch (IOException e) {
            aves.remove(ave);
            imagenes.eliminar(archivoImagen);
            throw e;
        }
        return ave;
    }

    // ------------------------------------------------------------------ READ

    /** Busca un ave por su nombre (sin distinguir mayúsculas); devuelve null si no existe. */
    public Ave buscar(String nombre) {
        int indice = indiceDe(nombre);
        return indice >= 0 ? aves.get(indice) : null;
    }

    public List<Ave> listar() {
        return Collections.unmodifiableList(new ArrayList<>(aves));
    }

    public List<Ave> listarPorTipo(TipoAve tipo) {
        List<Ave> resultado = new ArrayList<>();
        for (Ave ave : aves) {
            if (ave.getTipo() == tipo) {
                resultado.add(ave);
            }
        }
        return resultado;
    }

    // ---------------------------------------------------------------- UPDATE

    /**
     * Modifica un ave existente. Si nuevaImagen es null se conserva la imagen actual.
     * @throws IllegalStateException si el ave ya no existe o el nuevo nombre pertenece a otra ave
     */
    public Ave actualizar(String nombreOriginal, String nombre, String cientifico, TipoAve tipo,
                          File nuevaImagen) throws IOException {
        int indice = indiceDe(nombreOriginal);
        if (indice < 0) {
            throw new IllegalStateException("El ave \"" + nombreOriginal + "\" ya no existe.");
        }
        new Ave(nombre, cientifico, tipo, ""); // valida los datos
        int otro = indiceDe(nombre);
        if (otro >= 0 && otro != indice) {
            throw new IllegalStateException("Ya existe otra ave llamada \"" + nombre.trim() + "\".");
        }

        Ave anterior = aves.get(indice);
        String archivoImagen = anterior.getRutaImagen();
        if (nuevaImagen != null) {
            archivoImagen = imagenes.guardar(nuevaImagen, nombre);
        }
        Ave nueva = new Ave(nombre, cientifico, tipo, archivoImagen);
        aves.set(indice, nueva);
        try {
            repositorio.escribirTodas(aves);
        } catch (IOException e) {
            aves.set(indice, anterior);
            if (nuevaImagen != null) {
                imagenes.eliminar(archivoImagen);
            }
            throw e;
        }
        if (nuevaImagen != null) {
            imagenes.eliminar(anterior.getRutaImagen());
        }
        return nueva;
    }

    // ---------------------------------------------------------------- DELETE

    /** Elimina un ave y su imagen guardada. */
    public void eliminar(String nombre) throws IOException {
        int indice = indiceDe(nombre);
        if (indice < 0) {
            throw new IllegalStateException("El ave \"" + nombre + "\" no existe.");
        }
        Ave eliminada = aves.remove(indice);
        try {
            repositorio.escribirTodas(aves);
        } catch (IOException e) {
            aves.add(indice, eliminada);
            throw e;
        }
        imagenes.eliminar(eliminada.getRutaImagen());
    }

    // ------------------------------------------------------------- IMÁGENES

    /** Miniatura de la imagen guardada de un ave (null si no tiene). */
    public ImageIcon imagenDe(Ave ave, int ancho, int alto) {
        return imagenes.miniaturaGuardada(ave.getRutaImagen(), ancho, alto);
    }

    /** Miniatura de un archivo cualquiera (null si no es una imagen válida). */
    public ImageIcon miniatura(File archivo, int ancho, int alto) {
        return imagenes.miniatura(archivo, ancho, alto);
    }

    private int indiceDe(String nombre) {
        String buscado = nombre == null ? "" : nombre.trim();
        for (int i = 0; i < aves.size(); i++) {
            if (aves.get(i).getNombre().equalsIgnoreCase(buscado)) {
                return i;
            }
        }
        return -1;
    }
}
