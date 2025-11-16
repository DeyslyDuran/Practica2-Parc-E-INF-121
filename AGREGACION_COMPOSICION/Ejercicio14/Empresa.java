package Ejercicio14;

class Empresa {
    private String nombre;
    private Empleado[] empleados;
    private int cantidadEmpleados;
    private static final int MAX_EMPLEADOS = 50;

    public Empresa(String nombre) {
        this.nombre = nombre;
        this.empleados = new Empleado[MAX_EMPLEADOS];
        this.cantidadEmpleados = 0;
    }

    public boolean agregarEmpleado(Empleado empleado) {
        if (cantidadEmpleados >= MAX_EMPLEADOS) {
            System.out.println("✗ No se puede agregar más empleados. Capacidad máxima alcanzada.");
            return false;
        }

        empleados[cantidadEmpleados] = empleado;
        cantidadEmpleados++;
        System.out.println("✓ Empleado agregado: " + empleado.getNombre());
        return true;
    }

    public void mostrarInformacion() {
        System.out.println("\n" + "=".repeat(70));
        System.out.println("EMPRESA: " + nombre);
        System.out.println("=".repeat(70));
        System.out.println("Total de empleados: " + cantidadEmpleados);

        if (cantidadEmpleados == 0) {
            System.out.println("No hay empleados registrados.");
        } else {
            System.out.println("\nLista de empleados:");
            for (int i = 0; i < cantidadEmpleados; i++) {
                System.out.println("  " + (i + 1) + ". " + empleados[i]);
            }
        }
    }


    public Empleado buscarEmpleadoPorNombre(String nombre) {
        for (int i = 0; i < cantidadEmpleados; i++) {
            if (empleados[i].getNombre().equalsIgnoreCase(nombre)) {
                return empleados[i];
            }
        }
        return null;
    }

    public void mostrarEmpleadoBuscado(String nombre) {
        System.out.println("\n--- Buscando empleado: " + nombre + " ---");
        Empleado empleado = buscarEmpleadoPorNombre(nombre);

        if (empleado != null) {
            System.out.println("✓ Empleado encontrado:");
            System.out.println("  Nombre: " + empleado.getNombre());
            System.out.println("  Puesto: " + empleado.getPuesto());
            System.out.println("  Salario: Bs. " + String.format("%.2f", empleado.getSalario()));
        } else {
            System.out.println("✗ Empleado no encontrado.");
        }
    }

    public boolean eliminarEmpleadoPorNombre(String nombre) {
        for (int i = 0; i < cantidadEmpleados; i++) {
            if (empleados[i].getNombre().equalsIgnoreCase(nombre)) {
                System.out.println("✓ Eliminando empleado: " + empleados[i].getNombre());

                for (int j = i; j < cantidadEmpleados - 1; j++) {
                    empleados[j] = empleados[j + 1];
                }

                empleados[cantidadEmpleados - 1] = null;
                cantidadEmpleados--;
                return true;
            }
        }

        System.out.println("✗ Empleado '" + nombre + "' no encontrado.");
        return false;
    }

    public double calcularPromedioSalarial() {
        if (cantidadEmpleados == 0) {
            return 0;
        }

        double suma = 0;
        for (int i = 0; i < cantidadEmpleados; i++) {
            suma += empleados[i].getSalario();
        }

        return suma / cantidadEmpleados;
    }

    public void mostrarPromedioSalarial() {
        System.out.println("\n" + "=".repeat(70));
        System.out.println("PROMEDIO SALARIAL");
        System.out.println("=".repeat(70));

        if (cantidadEmpleados == 0) {
            System.out.println("No hay empleados para calcular el promedio.");
        } else {
            double promedio = calcularPromedioSalarial();
            System.out.println("Promedio salarial: Bs. " + String.format("%.2f", promedio));
        }
    }

    public void listarEmpleadosSalarioMayor(double salarioMinimo) {
        System.out.println("\n" + "=".repeat(70));
        System.out.println("EMPLEADOS CON SALARIO MAYOR A Bs. " +
                String.format("%.2f", salarioMinimo));
        System.out.println("=".repeat(70));

        boolean encontrado = false;

        for (int i = 0; i < cantidadEmpleados; i++) {
            if (empleados[i].getSalario() > salarioMinimo) {
                System.out.println("  • " + empleados[i]);
                encontrado = true;
            }
        }

        if (!encontrado) {
            System.out.println("No hay empleados con salario mayor a Bs. " +
                    String.format("%.2f", salarioMinimo));
        }
    }

    public String getNombre() {
        return nombre;
    }

    public int getCantidadEmpleados() {
        return cantidadEmpleados;
    }
}