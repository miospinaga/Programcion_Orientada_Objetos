package Hotel;

import java.awt.BorderLayout;
import java.awt.Container;
import java.awt.FlowLayout;
import java.awt.GridLayout;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.BorderFactory;
import javax.swing.BoxLayout;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JSpinner;
import javax.swing.SpinnerNumberModel;

/**
 * Muestra las diez habitaciones del hotel con su disponibilidad y permite
 * seleccionar la habitación que se va a ocupar.
 * Layouts: BorderLayout (ventana), GridLayout (habitaciones), BoxLayout (cada
 * habitación) y FlowLayout (selector inferior).
 */
public class VentanaHabitaciones extends JFrame implements ActionListener {
    private Container contenedor;
    private JLabel[] etiquetasHabitacion = new JLabel[Hotel.TOTAL_HABITACIONES];
    private JLabel[] etiquetasDisponibilidad = new JLabel[Hotel.TOTAL_HABITACIONES];
    private JLabel habitacionSeleccionada;
    private JSpinner campoHabitacionSeleccionada;
    private SpinnerNumberModel modeloSpinner;
    private JButton botonAceptar;
    private Hotel hotel;

    public VentanaHabitaciones(Hotel hotel) {
        this.hotel = hotel;
        inicio();
        setTitle("Habitaciones");
        setSize(760, 260);
        setLocationRelativeTo(null);
        setResizable(false);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
    }

    private void inicio() {
        contenedor = getContentPane();
        contenedor.setLayout(new BorderLayout());

        JPanel panelHabitaciones = new JPanel(new GridLayout(2, 5, 10, 10));
        panelHabitaciones.setBorder(BorderFactory.createEmptyBorder(25, 25, 10, 25));
        for (int i = 0; i < Hotel.TOTAL_HABITACIONES; i++) {
            Habitacion habitacion = hotel.getListaHabitaciones().get(i);
            etiquetasHabitacion[i] = new JLabel("Habitación " + habitacion.getNumeroHabitacion());
            etiquetasDisponibilidad[i] = new JLabel(habitacion.getDisponible() ? "Disponible" : "No disponible");
            JPanel celda = new JPanel();
            celda.setLayout(new BoxLayout(celda, BoxLayout.Y_AXIS));
            celda.add(etiquetasHabitacion[i]);
            celda.add(etiquetasDisponibilidad[i]);
            panelHabitaciones.add(celda);
        }
        contenedor.add(panelHabitaciones, BorderLayout.CENTER);

        JPanel panelSeleccion = new JPanel(new FlowLayout(FlowLayout.CENTER, 15, 10));
        habitacionSeleccionada = new JLabel("Habitación a reservar:");
        modeloSpinner = new SpinnerNumberModel(1, 1, Hotel.TOTAL_HABITACIONES, 1);
        campoHabitacionSeleccionada = new JSpinner(modeloSpinner);
        campoHabitacionSeleccionada.setPreferredSize(new java.awt.Dimension(55, 24));
        botonAceptar = new JButton("Aceptar");
        panelSeleccion.add(habitacionSeleccionada);
        panelSeleccion.add(campoHabitacionSeleccionada);
        panelSeleccion.add(botonAceptar);
        contenedor.add(panelSeleccion, BorderLayout.SOUTH);

        botonAceptar.addActionListener(this);
    }

    @Override
    public void actionPerformed(ActionEvent evento) {
        if (evento.getSource() == botonAceptar) {
            int habitacion = (int) campoHabitacionSeleccionada.getValue();
            if (!hotel.buscarHabitacionOcupada(habitacion)) {
                setVisible(false);
                dispose();
                new VentanaIngreso(hotel, habitacion).setVisible(true);
            } else {
                JOptionPane.showMessageDialog(this, "La habitación está ocupada",
                        "Mensaje", JOptionPane.INFORMATION_MESSAGE);
            }
        }
    }
}
