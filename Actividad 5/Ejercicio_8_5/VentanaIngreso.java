package Hotel;

import java.awt.Container;
import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.awt.Insets;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.time.format.ResolverStyle;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JTextField;

/**
 * Ventana para ingresar la fecha de ingreso y los datos del huésped que
 * tomará la habitación seleccionada (GridBagLayout).
 */
public class VentanaIngreso extends JFrame implements ActionListener {
    static final DateTimeFormatter FORMATO_FECHA =
            DateTimeFormatter.ofPattern("uuuu-MM-dd").withResolverStyle(ResolverStyle.STRICT);

    private Container contenedor;
    private JLabel habitacion, fechaIngreso, huesped, nombre, apellidos, documentoIdentidad;
    private JTextField campoFechaIngreso, campoNombre, campoApellidos, campoDocumentoIdentidad;
    private JButton aceptar, cancelar;
    private int numeroHabitacionReservada;
    private Hotel hotel;

    public VentanaIngreso(Hotel hotel, int numeroHabitacionReservada) {
        this.hotel = hotel;
        this.numeroHabitacionReservada = numeroHabitacionReservada;
        inicio();
        setTitle("Ingreso");
        setSize(290, 290);
        setLocationRelativeTo(null);
        setResizable(false);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
    }

    private void agregar(java.awt.Component componente, int x, int y, GridBagConstraints c) {
        c.gridx = x;
        c.gridy = y;
        contenedor.add(componente, c);
    }

    private void inicio() {
        contenedor = getContentPane();
        contenedor.setLayout(new GridBagLayout());
        GridBagConstraints c = new GridBagConstraints();
        c.fill = GridBagConstraints.HORIZONTAL;
        c.insets = new Insets(3, 3, 3, 3);

        habitacion = new JLabel("Habitación: " + numeroHabitacionReservada);
        agregar(habitacion, 0, 0, c);

        fechaIngreso = new JLabel("Fecha (aaaa-mm-dd):");
        campoFechaIngreso = new JTextField(10);
        agregar(fechaIngreso, 0, 1, c);
        agregar(campoFechaIngreso, 1, 1, c);

        huesped = new JLabel("Huésped");
        agregar(huesped, 0, 2, c);

        nombre = new JLabel("Nombre:");
        campoNombre = new JTextField(10);
        agregar(nombre, 0, 3, c);
        agregar(campoNombre, 1, 3, c);

        apellidos = new JLabel("Apellidos:");
        campoApellidos = new JTextField(10);
        agregar(apellidos, 0, 4, c);
        agregar(campoApellidos, 1, 4, c);

        documentoIdentidad = new JLabel("Doc. Identidad:");
        campoDocumentoIdentidad = new JTextField(10);
        agregar(documentoIdentidad, 0, 5, c);
        agregar(campoDocumentoIdentidad, 1, 5, c);

        aceptar = new JButton("Aceptar");
        cancelar = new JButton("Cancelar");
        agregar(aceptar, 0, 6, c);
        agregar(cancelar, 1, 6, c);

        aceptar.addActionListener(this);
        cancelar.addActionListener(this);
    }

    @Override
    public void actionPerformed(ActionEvent evento) {
        if (evento.getSource() == aceptar) {
            registrarIngreso();
        }
        if (evento.getSource() == cancelar) {
            dispose();
        }
    }

    private void error(String mensaje) {
        JOptionPane.showMessageDialog(this, mensaje, "Mensaje", JOptionPane.ERROR_MESSAGE);
    }

    private void registrarIngreso() {
        String textoFecha = campoFechaIngreso.getText().trim();
        String nombres = campoNombre.getText().trim();
        String apellidosTxt = campoApellidos.getText().trim();
        String documento = campoDocumentoIdentidad.getText().trim();

        // Los campos son obligatorios
        if (textoFecha.isEmpty() || nombres.isEmpty() || apellidosTxt.isEmpty() || documento.isEmpty()) {
            error("Todos los campos son obligatorios");
            return;
        }
        LocalDate fecha;
        try {
            fecha = LocalDate.parse(textoFecha, FORMATO_FECHA);
        } catch (DateTimeParseException e) {
            error("La fecha no está en el formato solicitado (aaaa-mm-dd)");
            return;
        }
        if (!documento.matches("\\d{1,15}")) {
            error("El documento de identidad debe ser numérico");
            return;
        }

        Huesped nuevo = new Huesped(nombres, apellidosTxt, documento);
        nuevo.setFechaIngreso(fecha);
        Habitacion h = hotel.buscarHabitacion(numeroHabitacionReservada);
        h.setHuesped(nuevo);
        h.setDisponible(false);
        JOptionPane.showMessageDialog(this, "El huésped ha sido registrado", "Mensaje",
                JOptionPane.INFORMATION_MESSAGE);
        dispose();
    }
}
