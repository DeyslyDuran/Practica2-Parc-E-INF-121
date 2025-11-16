package Ejercicio2;

public class Main {
    public static void main(String[] args) {

        Departamento depto1 = new Departamento("Tecnología", "Desarrollo de Software");

        Empleado emp1 = new Empleado("Carlos Pérez", "Desarrollador Senior", 3500.00);
        Empleado emp2 = new Empleado("Ana García", "Analista de Sistemas", 3000.00);
        Empleado emp3 = new Empleado("Luis Martínez", "Desarrollador Junior", 2500.00);
        Empleado emp4 = new Empleado("María López", "QA Tester", 2800.00);
        Empleado emp5 = new Empleado("Juan Rodríguez", "DevOps Engineer", 3800.00);

        depto1.agregarEmpleado(emp1);
        depto1.agregarEmpleado(emp2);
        depto1.agregarEmpleado(emp3);
        depto1.agregarEmpleado(emp4);
        depto1.agregarEmpleado(emp5);

        Departamento depto2 = new Departamento("Recursos Humanos", "Gestión de Personal");

        System.out.println("\n========================================");
        System.out.println("         ESTADO INICIAL");
        System.out.println("========================================");

        depto1.mostrarEmpleados();
        depto2.mostrarEmpleados();

        System.out.println("\n========================================");
        System.out.println("      CAMBIO DE SALARIOS");
        System.out.println("========================================");

        depto1.cambioSalario(10);

        System.out.println("\n========================================");
        System.out.println("      VERIFICAR PERTENENCIA");
        System.out.println("========================================");

        System.out.println("\n¿" + emp1.getNombre() + " pertenece a " + depto1.getNombre() + "? " +
                (depto1.tieneEmpleado(emp1) ? "SÍ" : "NO"));
        System.out.println("¿" + emp1.getNombre() + " pertenece a " + depto2.getNombre() + "? " +
                (depto2.tieneEmpleado(emp1) ? "SÍ" : "NO"));

        System.out.println("\n========================================");
        System.out.println("      MOVER EMPLEADOS");
        System.out.println("========================================");

        depto1.moverEmpleadosA(depto2);

        System.out.println("\n========================================");
        System.out.println("         ESTADO FINAL");
        System.out.println("========================================");

        depto1.mostrarEmpleados();
        depto2.mostrarEmpleados();

        System.out.println("\n>>> Verificación final:");
        System.out.println("¿" + emp1.getNombre() + " pertenece ahora a " + depto2.getNombre() + "? " +
                (depto2.tieneEmpleado(emp1) ? "SÍ" : "NO"));
    }
}