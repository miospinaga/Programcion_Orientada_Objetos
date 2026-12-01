package Hotel;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

/**
 * Hotel con diez habitaciones simples. Las cinco primeras cuestan $120.000
 * por día y las otras cinco $160.000 por día.
 */
public class Hotel {
    public static final int TOTAL_HABITACIONES = 10;
    public static final double PRECIO_ECONOMICA = 120000;
    public static final double PRECIO_SUPERIOR = 160000;

    private final List<Habitacion> listaHabitaciones = new ArrayList<>();

    public Hotel() {
        for (int numero = 1; numero <= TOTAL_HABITACIONES; numero++) {
            double precio = numero <= 5 ? PRECIO_ECONOMICA : PRECIO_SUPERIOR;
            listaHabitaciones.add(new Habitacion(numero, true, precio));
        }
    }

    public List<Habitacion> getListaHabitaciones() {
        return listaHabitaciones;
    }

    /** Devuelve la habitación con ese número o null si no existe. */
    public Habitacion buscarHabitacion(int numero) {
        for (Habitacion h : listaHabitaciones) {
            if (h.getNumeroHabitacion() == numero) {
                return h;
            }
        }
        return null;
    }

    /** true si la habitación existe y está ocupada. */
    public boolean buscarHabitacionOcupada(int numero) {
        Habitacion h = buscarHabitacion(numero);
        return h != null && !h.getDisponible();
    }

    /** Fecha de ingreso (aaaa-MM-dd) del huésped de la habitación, o "" si no hay. */
    public String buscarFechaIngresoHabitacion(int numero) {
        Habitacion h = buscarHabitacion(numero);
        if (h != null && h.getHuesped() != null) {
            LocalDate fecha = h.getHuesped().getFechaIngreso();
            return fecha.toString();
        }
        return "";
    }
}
