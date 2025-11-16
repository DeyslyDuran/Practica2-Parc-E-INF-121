package Ejercicio2;
import java.util.List;
import java.util.ArrayList;
public class Departamento {
    private String nombre;
    private String area;
    private List<Empleado> empleados;

    public Departamento(String nombre, String area) {
        this.nombre = nombre;
        this.area = area;
        this.empleados = new ArrayList<>();
    }

    public String getNombre() {
        return nombre;
    }

    public String getArea() {
        return area;
    }

    public List<Empleado> getEmpleados() {
        return empleados;
    }

    public void agregarEmpleado(Empleado empleado) {
        empleados.add(empleado);
        System.out.println(" Empleado " + empleado.getNombre() + " agregado al departamento " + nombre);
    }

    public void mostrarEmpleados() {
        System.out.println("\n--- Empleados del Departamento: " + nombre + " ---");
        System.out.println("Área: " + area);
        if (empleados.isEmpty()) {
            System.out.println("No hay empleados en este departamento.");
        } else {
            System.out.println("Total de empleados: " + empleados.size());
            for (int i = 0; i < empleados.size(); i++) {
                System.out.println((i + 1) + ". " + empleados.get(i));
            }
        }
        System.out.println("------------------------------------------");
    }

    public void cambioSalario(double porcentaje) {
        System.out.println("\n>>> Aplicando cambio de salario del " + porcentaje + "% en " + nombre);
        for (Empleado emp : empleados) {
            double sueldoActual = emp.getSueldo();
            double nuevoSueldo = sueldoActual + (sueldoActual * porcentaje / 100);
            emp.setSueldo(nuevoSueldo);
            System.out.println("  - " + emp.getNombre() + ": $" + sueldoActual + " → $" + nuevoSueldo);
        }
    }

    public boolean tieneEmpleado(Empleado empleado) {
        return empleados.contains(empleado);
    }

    public void moverEmpleadosA(Departamento destino) {
        System.out.println("\n>>> Moviendo empleados de " + this.nombre + " a " + destino.getNombre());

        if (empleados.isEmpty()) {
            System.out.println("No hay empleados para mover.");
            return;
        }
        List<Empleado> empleadosAMover = new ArrayList<>(empleados);
        for (Empleado emp : empleadosAMover) {
            destino.agregarEmpleado(emp);
        }
        empleados.clear();
        System.out.println("✓ Todos los empleados han sido movidos.");
    }

    @Override
    public String toString() {
        return "Departamento{nombre='" + nombre + "', area='" + area + "', empleados=" + empleados.size() + "}";
    }

}
