package Nomina;

import java.util.ArrayList;
import java.util.List;

/**
 * Contenedor de empleados. Calcula el total de la nómina y convierte los
 * datos a matriz (para la tabla) y a texto (para el archivo).
 */
public class ListaEmpleados {
    private List<Empleado> lista;
    private double totalNomina = 0;

    public ListaEmpleados() {
        lista = new ArrayList<>();
    }

    public void agregarEmpleado(Empleado e) {
        lista.add(e);
    }

    public int cantidad() {
        return lista.size();
    }

    /** Recalcula desde cero para no acumular valores en llamadas repetidas. */
    public double calcularTotalNomina() {
        totalNomina = 0;
        for (Empleado e : lista) {
            totalNomina += e.calcularNomina();
        }
        return totalNomina;
    }

    /** Matriz [empleados][3]: nombre, apellidos, sueldo. */
    public String[][] obtenerMatriz() {
        String[][] datos = new String[lista.size()][3];
        for (int i = 0; i < lista.size(); i++) {
            Empleado e = lista.get(i);
            datos[i][0] = e.getNombre();
            datos[i][1] = e.getApellidos();
            datos[i][2] = String.format("%.2f", e.calcularNomina());
        }
        return datos;
    }

    /** Texto con todos los datos de los empleados y el total de la nómina. */
    public String convertirTexto() {
        StringBuilder texto = new StringBuilder();
        for (Empleado e : lista) {
            texto.append("Nombre = ").append(e.getNombre()).append("\n")
                 .append("Apellidos = ").append(e.getApellidos()).append("\n")
                 .append("Cargo = ").append(e.getCargo()).append("\n")
                 .append("Género = ").append(e.getGenero()).append("\n")
                 .append("Salario por día = $").append(e.getSalarioDia()).append("\n")
                 .append("Días trabajados = ").append(e.getDiasTrabajados()).append("\n")
                 .append("Otros ingresos = $").append(e.getOtrosIngresos()).append("\n")
                 .append("Pagos por salud = $").append(e.getPagosSalud()).append("\n")
                 .append("Aportes pensiones = $").append(e.getAportePensiones()).append("\n")
                 .append("Sueldo mensual = $").append(String.format("%.2f", e.calcularNomina())).append("\n")
                 .append("---------\n");
        }
        texto.append("Total nómina = $").append(String.format("%.2f", calcularTotalNomina()));
        return texto.toString();
    }
}
