package Hotel;

/**
 * Punto de entrada del programa de ingreso y salida de huéspedes de un hotel.
 */
public class Principal {
    public static void main(String[] args) {
        Hotel hotel = new Hotel();
        VentanaPrincipal miVentanaPrincipal = new VentanaPrincipal(hotel);
        miVentanaPrincipal.setVisible(true);
    }
}
