package nomina;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

/** Guarda los empleados de la empresa y calcula los datos de la nómina. */
public class ListaEmpleados {
    private final List<Empleado> empleados = new ArrayList<>();

    public void agregar(Empleado e) {
        empleados.add(e);
    }

    public int cantidad() {
        return empleados.size();
    }

    public double calcularTotalNomina() {
        double total = 0;
        for (Empleado e : empleados) {
            total += e.calcularSalarioMensual();
        }
        return total;
    }

    /** Matriz con nombre, apellidos y sueldo mensual de cada empleado (para la tabla). */
    public Object[][] aMatriz() {
        Object[][] datos = new Object[empleados.size()][3];
        for (int i = 0; i < empleados.size(); i++) {
            Empleado e = empleados.get(i);
            datos[i][0] = e.getNombre();
            datos[i][1] = e.getApellidos();
            datos[i][2] = String.format(Locale.US, "$ %,.2f", e.calcularSalarioMensual());
        }
        return datos;
    }

    /** Contenido completo que se guarda en Nómina.txt. */
    public String aTexto() {
        StringBuilder sb = new StringBuilder();
        for (Empleado e : empleados) {
            sb.append("Nombre: ").append(e.getNombre()).append('\n')
              .append("Apellidos: ").append(e.getApellidos()).append('\n')
              .append("Cargo: ").append(e.getCargo()).append('\n')
              .append("Género: ").append(e.getGenero()).append('\n')
              .append(String.format(Locale.US, "Salario por día: $ %,.2f%n", e.getSalarioDia()))
              .append("Días trabajados: ").append(e.getDiasTrabajados()).append('\n')
              .append(String.format(Locale.US, "Otros ingresos: $ %,.2f%n", e.getOtrosIngresos()))
              .append(String.format(Locale.US, "Pagos por salud: $ %,.2f%n", e.getPagosSalud()))
              .append(String.format(Locale.US, "Aporte pensiones: $ %,.2f%n", e.getAportePensiones()))
              .append(String.format(Locale.US, "Sueldo mensual: $ %,.2f%n", e.calcularSalarioMensual()))
              .append("----------------------------\n");
        }
        sb.append(String.format(Locale.US, "TOTAL NÓMINA: $ %,.2f%n", calcularTotalNomina()));
        return sb.toString();
    }
}
