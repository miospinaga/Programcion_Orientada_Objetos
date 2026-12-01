package Hotel;

import java.time.LocalDate;
import java.time.temporal.ChronoUnit;

/**
 * Huésped del hotel: ocupa una habitación entre una fecha de ingreso y una
 * fecha de salida.
 */
public class Huesped {
    private String nombres;
    private String apellidos;
    private String documentoIdentidad;
    private LocalDate fechaIngreso;
    private LocalDate fechaSalida;

    public Huesped(String nombres, String apellidos, String documentoIdentidad) {
        this.nombres = nombres;
        this.apellidos = apellidos;
        this.documentoIdentidad = documentoIdentidad;
    }

    public String getNombres() { return nombres; }
    public String getApellidos() { return apellidos; }
    public String getDocumentoIdentidad() { return documentoIdentidad; }
    public LocalDate getFechaIngreso() { return fechaIngreso; }
    public LocalDate getFechaSalida() { return fechaSalida; }

    public void setFechaIngreso(LocalDate fecha) { this.fechaIngreso = fecha; }
    public void setFechaSalida(LocalDate fecha) { this.fechaSalida = fecha; }

    /** Días de alojamiento entre la fecha de ingreso y la de salida. */
    public int obtenerDiasAlojamiento() {
        return (int) ChronoUnit.DAYS.between(fechaIngreso, fechaSalida);
    }
}
