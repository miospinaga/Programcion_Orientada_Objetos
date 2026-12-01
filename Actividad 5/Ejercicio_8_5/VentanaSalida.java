package Hotel;

import java.awt.Container;
import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.awt.Insets;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.text.NumberFormat;
import java.time.LocalDate;
import java.time.format.DateTimeParseException;
import java.util.Locale;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JTextField;
import javax.swing.event.DocumentEvent;
import javax.swing.event.DocumentListener;

/**
 * Ventana para registrar la salida de un huésped y calcular el pago de
 * acuerdo con los días de alojamiento (GridBagLayout).
 */
public class VentanaSalida extends JFrame implements ActionListener {
    private Container contenedor;
    private JLabel habitacion, huesped, fechaIngreso, fechaSalida, cantidadDias, totalPago;
    private JTextField campoFechaSalida;
    private JButton calcular, registrarSalida;
    private Hotel hotel;
    private int numeroHabitacion;
    private Habitacion habitacionOcupada;

    public VentanaSalida(Hotel hotel, int numero) {
        this.hotel = hotel;
        this.numeroHabitacion = numero;
        this.habitacionOcupada = hotel.buscarHabitacion(numero);
        inicio();
        setTitle("Salida huéspedes");
        setSize(300, 330);
        setLocationRelativeTo(null);
        setResizable(false);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
    }

    private void agregar(java.awt.Component componente, int y, GridBagConstraints c) {
        c.gridx = 0;
        c.gridy = y;
        contenedor.add(componente, c);
    }

    private void inicio() {
        contenedor = getContentPane();
        contenedor.setLayout(new GridBagLayout());
        GridBagConstraints c = new GridBagConstraints();
        c.fill = GridBagConstraints.HORIZONTAL;
        c.insets = new Insets(3, 10, 3, 10);

        habitacion = new JLabel("Habitación: " + numeroHabitacion);
        agregar(habitacion, 0, c);

        Huesped h = habitacionOcupada.getHuesped();
        huesped = new JLabel("Huésped: " + h.getNombres() + " " + h.getApellidos());
        agregar(huesped, 1, c);

        fechaIngreso = new JLabel("Fecha de ingreso: " + hotel.buscarFechaIngresoHabitacion(numeroHabitacion));
        agregar(fechaIngreso, 2, c);

        fechaSalida = new JLabel("Fecha de salida (aaaa-mm-dd): ");
        agregar(fechaSalida, 3, c);

        campoFechaSalida = new JTextField(10);
        agregar(campoFechaSalida, 4, c);

        calcular = new JButton("Calcular");
        agregar(calcular, 5, c);

        cantidadDias = new JLabel("Cantidad de días: ");
        agregar(cantidadDias, 6, c);

        totalPago = new JLabel("Total: $");
        agregar(totalPago, 7, c);

        registrarSalida = new JButton("Registrar Salida");
        registrarSalida.setEnabled(false); // se habilita al calcular un pago válido
        agregar(registrarSalida, 8, c);

        calcular.addActionListener(this);
        registrarSalida.addActionListener(this);

        // Si se edita la fecha después de calcular, hay que volver a calcular
        campoFechaSalida.getDocument().addDocumentListener(new DocumentListener() {
            private void invalidar() {
                registrarSalida.setEnabled(false);
                cantidadDias.setText("Cantidad de días: ");
                totalPago.setText("Total: $");
            }
            public void insertUpdate(DocumentEvent e) { invalidar(); }
            public void removeUpdate(DocumentEvent e) { invalidar(); }
            public void changedUpdate(DocumentEvent e) { invalidar(); }
        });
    }

    @Override
    public void actionPerformed(ActionEvent evento) {
        if (evento.getSource() == calcular) {
            calcularPago();
        }
        if (evento.getSource() == registrarSalida) {
            habitacionOcupada.setHuesped(null);
            habitacionOcupada.setDisponible(true);
            JOptionPane.showMessageDialog(this, "Se ha registrado la salida del huésped", "Mensaje",
                    JOptionPane.INFORMATION_MESSAGE);
            dispose();
        }
    }

    private void calcularPago() {
        try {
            LocalDate salida = LocalDate.parse(campoFechaSalida.getText().trim(), VentanaIngreso.FORMATO_FECHA);
            Huesped h = habitacionOcupada.getHuesped();
            if (salida.isAfter(h.getFechaIngreso())) {
                h.setFechaSalida(salida);
                int dias = h.obtenerDiasAlojamiento();
                double valor = dias * habitacionOcupada.getPrecioDia();
                cantidadDias.setText("Cantidad de días: " + dias);
                totalPago.setText("Total: " + NumberFormat.getCurrencyInstance(Locale.forLanguageTag("es-CO")).format(valor));
                registrarSalida.setEnabled(true);
            } else {
                JOptionPane.showMessageDialog(this,
                        "La fecha de salida debe ser mayor que la de ingreso", "Mensaje",
                        JOptionPane.ERROR_MESSAGE);
            }
        } catch (DateTimeParseException e) {
            JOptionPane.showMessageDialog(this, "La fecha no está en el formato solicitado (aaaa-mm-dd)",
                    "Mensaje", JOptionPane.ERROR_MESSAGE);
        }
    }
}
