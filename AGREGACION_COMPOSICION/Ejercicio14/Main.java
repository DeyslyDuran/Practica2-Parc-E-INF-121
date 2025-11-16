package Ejercicio14;

public class Main {
    public static void main(String[] args) {
        System.out.println("        SISTEMA DE GESTIÓN EMPRESA-EMPLEADOS      ");

        System.out.println("\n--- a) Creando empresa y agregando empleados ---\n");

        Empresa empresa = new Empresa("TechSolutions Bolivia");

        Empleado emp1 = new Empleado("Juan Pérez", "Gerente General", 15000.00);
        Empleado emp2 = new Empleado("María González", "Desarrolladora Senior", 12000.00);
        Empleado emp3 = new Empleado("Carlos Rodríguez", "Analista de Sistemas", 8500.00);
        Empleado emp4 = new Empleado("Ana Martínez", "Diseñadora UX/UI", 9000.00);
        Empleado emp5 = new Empleado("Luis Fernández", "Desarrollador Junior", 6000.00);
        Empleado emp6 = new Empleado("Laura Castro", "Gerente de Ventas", 13000.00);
        Empleado emp7 = new Empleado("Pedro Ramírez", "Contador", 7500.00);
        Empleado emp8 = new Empleado("Sofia Torres", "Asistente Administrativa", 5000.00);

        empresa.agregarEmpleado(emp1);
        empresa.agregarEmpleado(emp2);
        empresa.agregarEmpleado(emp3);
        empresa.agregarEmpleado(emp4);
        empresa.agregarEmpleado(emp5);
        empresa.agregarEmpleado(emp6);
        empresa.agregarEmpleado(emp7);
        empresa.agregarEmpleado(emp8);

        System.out.println("\n--- b) Mostrando información de la empresa ---");
        empresa.mostrarInformacion();

        System.out.println("\n--- c) Buscando empleados ---");
        empresa.mostrarEmpleadoBuscado("María González");
        empresa.mostrarEmpleadoBuscado("Pedro Ramírez");
        empresa.mostrarEmpleadoBuscado("Roberto Silva");

        System.out.println("\n--- d) Eliminando empleados ---\n");
        empresa.eliminarEmpleadoPorNombre("Luis Fernández");
        empresa.eliminarEmpleadoPorNombre("Roberto Silva");

        empresa.mostrarInformacion();

        System.out.println("\n--- e) Calculando promedio salarial ---");
        empresa.mostrarPromedioSalarial();
        System.out.println("\n--- e) Listando empleados por salario ---");
        empresa.listarEmpleadosSalarioMayor(10000.00);
        empresa.listarEmpleadosSalarioMayor(8000.00);
        empresa.listarEmpleadosSalarioMayor(5000.00);

        System.out.println("\n" + "=".repeat(70));
        System.out.println("DEMOSTRANDO AGREGACIÓN:");
        System.out.println("=".repeat(70));
        System.out.println("✓ Los empleados existen independientemente de la empresa");
        System.out.println("✓ Un empleado puede ser removido de la empresa sin ser destruido");
        System.out.println("✓ Los empleados no son 'propiedad' de la empresa");
        System.out.println("=".repeat(70));

        System.out.println("\nEl empleado eliminado '" + emp5.getNombre() +
                "' aún existe:");
        System.out.println("  " + emp5);
        System.out.println("\n(Aunque fue removido de la empresa, el objeto sigue existiendo)");

        System.out.println("\n" + "=".repeat(70));
        System.out.println("SISTEMA FINALIZADO EXITOSAMENTE");
        System.out.println("=".repeat(70));
    }
}