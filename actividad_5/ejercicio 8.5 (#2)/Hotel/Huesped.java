package hotel;

import java.time.LocalDate;
import java.time.temporal.ChronoUnit;

/** Modela un huésped que ocupa una habitación durante varios días. */
public class Huesped {
    private final String nombres;
    private final String apellidos;
    private final String documentoIdentidad;
    private final LocalDate fechaIngreso;
    private LocalDate fechaSalida;

    public Huesped(String nombres, String apellidos, String documentoIdentidad, LocalDate fechaIngreso) {
        this.nombres = nombres;
        this.apellidos = apellidos;
        this.documentoIdentidad = documentoIdentidad;
        this.fechaIngreso = fechaIngreso;
    }

    public String getNombres() { return nombres; }
    public String getApellidos() { return apellidos; }
    public String getDocumentoIdentidad() { return documentoIdentidad; }
    public LocalDate getFechaIngreso() { return fechaIngreso; }
    public LocalDate getFechaSalida() { return fechaSalida; }

    public void setFechaSalida(LocalDate fechaSalida) {
        this.fechaSalida = fechaSalida;
    }

    /** Días de alojamiento entre la fecha de ingreso y la de salida. */
    public long calcularDiasAlojamiento() {
        if (fechaSalida == null) {
            throw new IllegalStateException("Aún no se ha definido la fecha de salida.");
        }
        return ChronoUnit.DAYS.between(fechaIngreso, fechaSalida);
    }
}
