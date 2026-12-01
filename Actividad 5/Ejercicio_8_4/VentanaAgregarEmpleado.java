package Nomina;

import java.awt.Container;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.ButtonGroup;
import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JRadioButton;
import javax.swing.JSpinner;
import javax.swing.JTextField;
import javax.swing.SpinnerNumberModel;

/**
 * Ventana para ingresar los datos de un empleado y agregarlo a la lista.
 */
public class VentanaAgregarEmpleado extends JFrame implements ActionListener {
    private Container contenedor;
    private ListaEmpleados lista;
    private JLabel nombre, apellidos, cargo, salarioDia, numeroDias, genero,
            otrosIngresos, aportesSalud, pensiones;
    private JTextField campoNombre, campoApellidos, campoSalarioDia,
            campoOtrosIngresos, campoAportesSalud, campoPensiones;
    private ButtonGroup grupoGenero;
    private JRadioButton masculino, femenino;
    private JComboBox<TipoCargo> campoCargo;
    private JSpinner campoNumeroDias;
    private SpinnerNumberModel modeloSpinner;
    private JButton agregar, limpiar;

    public VentanaAgregarEmpleado(ListaEmpleados lista) {
        this.lista = lista;
        inicio();
        setTitle("Agregar Empleado");
        setSize(300, 400);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setResizable(false);
    }

    private JLabel etiqueta(String texto, int y) {
        JLabel l = new JLabel(texto);
        l.setBounds(20, y, 135, 23);
        contenedor.add(l);
        return l;
    }

    private JTextField campo(int y) {
        JTextField t = new JTextField();
        t.setBounds(160, y, 100, 23);
        contenedor.add(t);
        return t;
    }

    public void inicio() {
        contenedor = getContentPane();
        contenedor.setLayout(null);

        nombre = etiqueta("Nombre:", 20);
        campoNombre = campo(20);
        apellidos = etiqueta("Apellidos:", 50);
        campoApellidos = campo(50);

        cargo = etiqueta("Cargo:", 80);
        campoCargo = new JComboBox<>(TipoCargo.values());
        campoCargo.setBounds(160, 80, 100, 23);
        contenedor.add(campoCargo);

        genero = new JLabel("Género:");
        genero.setBounds(20, 110, 100, 30);
        grupoGenero = new ButtonGroup();
        masculino = new JRadioButton("Masculino", true);
        masculino.setBounds(160, 110, 100, 30);
        femenino = new JRadioButton("Femenino");
        femenino.setBounds(160, 140, 100, 30);
        grupoGenero.add(masculino);
        grupoGenero.add(femenino);
        contenedor.add(genero);
        contenedor.add(masculino);
        contenedor.add(femenino);

        salarioDia = etiqueta("Salario por día:", 170);
        campoSalarioDia = campo(170);

        numeroDias = etiqueta("Días trabajados:", 200);
        modeloSpinner = new SpinnerNumberModel(30, 1, 31, 1);
        campoNumeroDias = new JSpinner(modeloSpinner);
        campoNumeroDias.setBounds(160, 200, 50, 23);
        contenedor.add(campoNumeroDias);

        otrosIngresos = etiqueta("Otros ingresos:", 230);
        campoOtrosIngresos = campo(230);
        aportesSalud = etiqueta("Pagos por salud:", 260);
        campoAportesSalud = campo(260);
        pensiones = etiqueta("Aportes pensiones:", 290);
        campoPensiones = campo(290);

        agregar = new JButton("Agregar");
        agregar.setBounds(20, 325, 100, 25);
        agregar.addActionListener(this);
        limpiar = new JButton("Borrar");
        limpiar.setBounds(160, 325, 100, 25);
        limpiar.addActionListener(this);
        contenedor.add(agregar);
        contenedor.add(limpiar);
    }

    public void limpiarCampos() {
        campoNombre.setText("");
        campoApellidos.setText("");
        campoCargo.setSelectedIndex(0);
        masculino.setSelected(true);
        campoSalarioDia.setText("");
        modeloSpinner.setValue(30);
        campoOtrosIngresos.setText("");
        campoAportesSalud.setText("");
        campoPensiones.setText("");
    }

    @Override
    public void actionPerformed(ActionEvent evento) {
        if (evento.getSource() == agregar) {
            anadirEmpleado();
        }
        if (evento.getSource() == limpiar) {
            int resp = JOptionPane.showConfirmDialog(this,
                    "¿Desea borrar los datos ingresados?", "Confirmación",
                    JOptionPane.YES_NO_OPTION);
            if (resp == JOptionPane.YES_OPTION) {
                limpiarCampos();
            }
        }
    }

    private void anadirEmpleado() {
        try {
            String valor1 = campoNombre.getText().trim();
            String valor2 = campoApellidos.getText().trim();
            if (valor1.isEmpty() || valor2.isEmpty()) {
                throw new IllegalArgumentException("Nombre y apellidos son obligatorios");
            }
            TipoCargo tipoC = (TipoCargo) campoCargo.getSelectedItem();
            TipoGenero tipoG = masculino.isSelected()
                    ? TipoGenero.MASCULINO : TipoGenero.FEMENINO;
            double valor3 = Double.parseDouble(campoSalarioDia.getText().trim());
            int valor4 = (int) campoNumeroDias.getValue();
            double valor5 = Double.parseDouble(campoOtrosIngresos.getText().trim());
            double valor6 = Double.parseDouble(campoAportesSalud.getText().trim());
            double valor7 = Double.parseDouble(campoPensiones.getText().trim());

            lista.agregarEmpleado(new Empleado(valor1, valor2, tipoC, tipoG,
                    valor3, valor4, valor5, valor6, valor7));
            JOptionPane.showMessageDialog(this, "El empleado ha sido agregado",
                    "Mensaje", JOptionPane.INFORMATION_MESSAGE);
            limpiarCampos();
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this,
                    "Campo vacío o error en el formato de número",
                    "Error", JOptionPane.ERROR_MESSAGE);
        }
    }
}
