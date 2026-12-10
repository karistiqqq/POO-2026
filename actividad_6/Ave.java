package aves;

/** Modela un ave registrada en el clasificador. Es inmutable: para modificarla se crea una nueva. */
public class Ave {
    /** Separador de campos de cada línea del archivo de texto. */
    public static final String SEPARADOR = "!!";

    private final String nombre;
    private final String nombreCientifico;
    private final TipoAve tipo;
    private final String rutaImagen;

    /**
     * @param nombre           nombre común del ave (obligatorio, es la clave del registro)
     * @param nombreCientifico nombre científico (opcional)
     * @param tipo             tipo de ave (obligatorio)
     * @param rutaImagen       nombre del archivo de imagen guardado (opcional)
     * @throws IllegalArgumentException si falta un dato obligatorio o algún campo tiene caracteres no permitidos
     */
    public Ave(String nombre, String nombreCientifico, TipoAve tipo, String rutaImagen) {
        this.nombre = limpiar(nombre);
        this.nombreCientifico = limpiar(nombreCientifico);
        this.rutaImagen = limpiar(rutaImagen);
        this.tipo = tipo;
        if (this.nombre.isEmpty()) {
            throw new IllegalArgumentException("El nombre del ave es obligatorio.");
        }
        if (tipo == null) {
            throw new IllegalArgumentException("Debe elegir el tipo de ave.");
        }
    }

    public String getNombre() { return nombre; }
    public String getNombreCientifico() { return nombreCientifico; }
    public TipoAve getTipo() { return tipo; }
    public String getRutaImagen() { return rutaImagen; }

    /** Convierte el ave en una línea de texto para guardarla en el archivo. */
    public String aLinea() {
        return String.join(SEPARADOR, nombre, nombreCientifico, tipo.name(), rutaImagen);
    }

    /** Crea un ave a partir de una línea del archivo (nombre!!científico!!TIPO!!imagen). */
    public static Ave desdeLinea(String linea) {
        String[] partes = linea.split(java.util.regex.Pattern.quote(SEPARADOR), -1);
        if (partes.length != 4) {
            throw new IllegalArgumentException("Línea con formato incorrecto: " + linea);
        }
        return new Ave(partes[0], partes[1], TipoAve.valueOf(partes[2]), partes[3]);
    }

    private static String limpiar(String texto) {
        String limpio = texto == null ? "" : texto.trim();
        if (limpio.contains(SEPARADOR) || limpio.contains("\n") || limpio.contains("\r")) {
            throw new IllegalArgumentException(
                    "Los campos no pueden contener \"" + SEPARADOR + "\" ni saltos de línea.");
        }
        return limpio;
    }
}
