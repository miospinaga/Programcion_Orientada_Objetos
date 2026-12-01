package Nomina;

import java.awt.Container;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.OutputStreamWriter;
import java.nio.charset.StandardCharsets;
import javax.swing.JFileChooser;
import javax.swing.JFrame;
import javax.swing.JMenu;
import javax.swing.JMenuBar;
import javax.swing.JMenuItem;
import javax.swing.JOptionPane;
import javax.swing.JSeparator;

/**
 * Ventana principal con la barra de menús: agregar empleado, calcular
 * nómina y guardar archivo.
 */
public class VentanaPrincipal extends JFrame implements ActionListener {
    private Container contenedor;
    private ListaEmpleados empleados;
    private JMenuBar barraMenu;
    private JMenu menuOpciones;
    private JMenuItem itemMenu1, itemMenu2, itemMenu3;

    public VentanaPrincipal() {
        empleados = new ListaEmpleados();
        inicio();
        setTitle("Nómina");
        setSize(280, 380);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setResizable(false);
    }

    public void inicio() {
        contenedor = getContentPane();
        contenedor.setLayout(null);

        barraMenu = new JMenuBar();
        menuOpciones = new JMenu("Menú");
        itemMenu1 = new JMenuItem("Agregar empleado");
        itemMenu2 = new JMenuItem("Calcular nómina");
        itemMenu3 = new JMenuItem("Guardar archivo");
        menuOpciones.add(itemMenu1);
        menuOpciones.add(itemMenu2);
        menuOpciones.add(new JSeparator());
        menuOpciones.add(itemMenu3);
        barraMenu.add(menuOpciones);
        setJMenuBar(barraMenu);

        itemMenu1.addActionListener(this);
        itemMenu2.addActionListener(this);
        itemMenu3.addActionListener(this);
    }

    @Override
    public void actionPerformed(ActionEvent evento) {
        if (evento.getSource() == itemMenu1) {
            new VentanaAgregarEmpleado(empleados).setVisible(true);
        }
        if (evento.getSource() == itemMenu2) {
            if (empleados.cantidad() == 0) {
                JOptionPane.showMessageDialog(this,
                        "Aún no hay empleados registrados.",
                        "Advertencia", JOptionPane.WARNING_MESSAGE);
                return;
            }
            new VentanaNomina(empleados).setVisible(true);
        }
        if (evento.getSource() == itemMenu3) {
            guardarArchivo();
        }
    }

    /** Pide una carpeta y genera allí el archivo Nómina.txt. */
    private void guardarArchivo() {
        if (empleados.cantidad() == 0) {
            JOptionPane.showMessageDialog(this,
                    "No hay datos para guardar. Agregue al menos un empleado.",
                    "Advertencia", JOptionPane.WARNING_MESSAGE);
            return;
        }
        JFileChooser fc = new JFileChooser();
        fc.setDialogTitle("Seleccione la carpeta donde guardar Nómina.txt");
        fc.setFileSelectionMode(JFileChooser.DIRECTORIES_ONLY);
        if (fc.showOpenDialog(this) != JFileChooser.APPROVE_OPTION) {
            return;
        }
        File directorio = fc.getSelectedFile();
        File archivo = new File(directorio, "Nómina.txt");

        if (archivo.exists()) {
            int resp = JOptionPane.showConfirmDialog(this,
                    "Ya existe Nómina.txt en esa carpeta. ¿Desea reemplazarlo?",
                    "Confirmación", JOptionPane.YES_NO_OPTION,
                    JOptionPane.QUESTION_MESSAGE);
            if (resp != JOptionPane.YES_OPTION) {
                return;
            }
        }
        try (BufferedWriter bw = new BufferedWriter(new OutputStreamWriter(
                new FileOutputStream(archivo), StandardCharsets.UTF_8))) {
            bw.write(empleados.convertirTexto());
            JOptionPane.showMessageDialog(this,
                    "El archivo Nómina.txt se ha creado en:\n" + directorio.getAbsolutePath(),
                    "Mensaje", JOptionPane.INFORMATION_MESSAGE);
        } catch (IOException e) {
            JOptionPane.showMessageDialog(this,
                    "No se pudo crear el archivo: " + e.getMessage(),
                    "Error", JOptionPane.ERROR_MESSAGE);
        }
    }
}
