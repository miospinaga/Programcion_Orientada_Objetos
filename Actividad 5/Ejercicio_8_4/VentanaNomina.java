package Nomina;

import java.awt.Container;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.table.DefaultTableModel;

/**
 * Ventana que muestra en una tabla los empleados y el total de la nómina.
 */
public class VentanaNomina extends JFrame {
    private Container contenedor;
    private ListaEmpleados lista;
    private JLabel empleados, nomina;
    private JTable tabla;

    public VentanaNomina(ListaEmpleados lista) {
        this.lista = lista;
        inicio();
        setTitle("Nómina de Empleados");
        setSize(350, 280);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setResizable(false);
    }

    public void inicio() {
        contenedor = getContentPane();
        contenedor.setLayout(null);

        empleados = new JLabel("Lista de empleados:");
        empleados.setBounds(20, 10, 135, 23);

        String[][] datos = lista.obtenerMatriz();
        String[] titulos = {"NOMBRE", "APELLIDOS", "SUELDO"};
        DefaultTableModel modelo = new DefaultTableModel(datos, titulos) {
            @Override
            public boolean isCellEditable(int fila, int columna) {
                return false;
            }
        };
        tabla = new JTable(modelo);
        JScrollPane scroll = new JScrollPane(tabla);
        scroll.setBounds(20, 40, 310, 130);

        nomina = new JLabel("Total nómina mensual = $ "
                + String.format("%.2f", lista.calcularTotalNomina()));
        nomina.setBounds(20, 180, 300, 23);

        contenedor.add(empleados);
        contenedor.add(scroll);
        contenedor.add(nomina);
    }
}
