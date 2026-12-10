package aves;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.OutputStreamWriter;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.List;

/** Lee y escribe las aves en un archivo de texto: un ave por línea. */
public class RepositorioAves {
    private final File archivo;

    public RepositorioAves(File archivo) {
        this.archivo = archivo;
    }

    /** Lee todas las aves del archivo. Si el archivo no existe devuelve una lista vacía. */
    public List<Ave> leerTodas() throws IOException {
        List<Ave> aves = new ArrayList<>();
        if (!archivo.exists()) {
            return aves;
        }
        try (BufferedReader lector = new BufferedReader(
                new InputStreamReader(new FileInputStream(archivo), StandardCharsets.UTF_8))) {
            String linea;
            while ((linea = lector.readLine()) != null) {
                if (linea.trim().isEmpty()) {
                    continue;
                }
                try {
                    aves.add(Ave.desdeLinea(linea));
                } catch (IllegalArgumentException e) {
                    // Se ignora la línea dañada para no perder el resto de los registros
                }
            }
        }
        return aves;
    }

    /** Reescribe el archivo completo con la lista de aves dada. */
    public void escribirTodas(List<Ave> aves) throws IOException {
        File carpeta = archivo.getParentFile();
        if (carpeta != null) {
            carpeta.mkdirs();
        }
        try (BufferedWriter escritor = new BufferedWriter(
                new OutputStreamWriter(new FileOutputStream(archivo), StandardCharsets.UTF_8))) {
            for (Ave ave : aves) {
                escritor.write(ave.aLinea());
                escritor.newLine();
            }
        }
    }
}
