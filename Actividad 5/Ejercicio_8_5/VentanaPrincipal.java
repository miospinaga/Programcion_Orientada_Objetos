package Hotel;

import java.awt.Container;
import java.awt.Font;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JMenu;
import javax.swing.JMenuBar;
import javax.swing.JMenuItem;
import javax.swing.JOptionPane;
import javax.swing.SwingConstants;

/**
 * Ventana principal con el menú: consultar habitaciones y salida de huéspedes.
 */
public class VentanaPrincipal extends JFrame implements ActionListener {
    private Container contenedor;
    private JMenuBar barraMenu;
    private JMenu menuOpciones;
    private JMenuItem itemMenu1, itemMenu2;
    private Hotel hotel;

    public VentanaPrincipal(Hotel hotel) {
        this.hotel = hotel;
        inicio();
        setTitle("Hotel");
        setSize(280, 380);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setResizable(false);
    }

    private void inicio() {
        contenedor = getContentPane();

        JLabel titulo = new JLabel("<html><div style='text-align:center'>Gestión de huéspedes<br>"
                + "<span style='font-size:10px'>Use el menú para empezar</span></div></html>",
                SwingConstants.CENTER);
        titulo.setFont(titulo.getFont().deriveFont(Font.BOLD, 16f));
        contenedor.add(titulo);

        barraMenu = new JMenuBar();
        menuOpciones = new JMenu("Menú");
        itemMenu1 = new JMenuItem("Consultar habitaciones");
        itemMenu2 = new JMenuItem("Salida de huéspedes");
        menuOpciones.add(itemMenu1);
        menuOpciones.add(itemMenu2);
        barraMenu.add(menuOpciones);
        setJMenuBar(barraMenu);

        itemMenu1.addActionListener(this);
        itemMenu2.addActionListener(this);
    }

    @Override
    public void actionPerformed(ActionEvent evento) {
        if (evento.getSource() == itemMenu1) {
            new VentanaHabitaciones(hotel).setVisible(true);
        }
        if (evento.getSource() == itemMenu2) {
            solicitarSalida();
        }
    }

    private void solicitarSalida() {
        String texto = JOptionPane.showInputDialog(this, "Ingrese número de habitación",
                "Salida de huéspedes", JOptionPane.QUESTION_MESSAGE);
        if (texto == null) {
            return; // el usuario canceló
        }
        try {
            int numero = Integer.parseInt(texto.trim());
            if (numero < 1 || numero > Hotel.TOTAL_HABITACIONES) {
                JOptionPane.showMessageDialog(this,
                        "El número de habitación debe estar entre 1 y " + Hotel.TOTAL_HABITACIONES,
                        "Mensaje", JOptionPane.ERROR_MESSAGE);
            } else if (hotel.buscarHabitacionOcupada(numero)) {
                new VentanaSalida(hotel, numero).setVisible(true);
            } else {
                JOptionPane.showMessageDialog(this, "La habitación ingresada no ha sido ocupada",
                        "Mensaje", JOptionPane.INFORMATION_MESSAGE);
            }
        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(this, "Campo nulo o error en formato de número",
                    "Error", JOptionPane.ERROR_MESSAGE);
        }
    }
}
