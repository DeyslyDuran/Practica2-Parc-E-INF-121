package Ejercicio12;

public class Main {
    public static void main(String[] args) {

        System.out.println("   SISTEMA HOSPITAL-DOCTOR                 ");

        System.out.println("\n--- Creando Doctores ---\n");

        Doctor doctor1 = new Doctor("Juan Pérez", "Cardiología");
        Doctor doctor2 = new Doctor("María González", "Pediatría");
        Doctor doctor3 = new Doctor("Carlos Rodríguez", "Neurología");
        Doctor doctor4 = new Doctor("Ana Martínez", "Traumatología");
        Doctor doctor5 = new Doctor("Luis Fernández", "Dermatología");

        System.out.println("✓ " + doctor1);
        System.out.println("✓ " + doctor2);
        System.out.println("✓ " + doctor3);
        System.out.println("✓ " + doctor4);
        System.out.println("✓ " + doctor5);

        System.out.println("\n--- Creando Hospitales ---\n");

        Hospital hospital1 = new Hospital("Hospital San Juan de Dios");
        Hospital hospital2 = new Hospital("Clínica del Sur");
        Hospital hospital3 = new Hospital("Hospital Obrero");

        System.out.println("✓ Hospital creado: " + hospital1.getNombre());
        System.out.println("✓ Hospital creado: " + hospital2.getNombre());
        System.out.println("✓ Hospital creado: " + hospital3.getNombre());

        System.out.println("\n--- Asignando Doctores a Hospitales ---\n");


        hospital1.asignarDoctor(doctor1);
        hospital2.asignarDoctor(doctor1);

        hospital1.asignarDoctor(doctor2);
        hospital2.asignarDoctor(doctor2);
        hospital3.asignarDoctor(doctor2);

        hospital1.asignarDoctor(doctor3);

        hospital2.asignarDoctor(doctor4);
        hospital3.asignarDoctor(doctor4);

        hospital3.asignarDoctor(doctor5);

        System.out.println();
        hospital1.asignarDoctor(doctor1);

        System.out.println("\n");
        hospital1.mostrarDoctores();
        hospital2.mostrarDoctores();
        hospital3.mostrarDoctores();

        System.out.println("\n" + "=".repeat(60));
        System.out.println("DEMOSTRANDO AGREGACIÓN:");
        System.out.println("=".repeat(60));
        System.out.println("✓ El Dr. " + doctor1.getNombre() + " trabaja en:");
        for (Hospital h : new Hospital[]{hospital1, hospital2, hospital3}) {
            if (h.getDoctores().contains(doctor1)) {
                System.out.println("  • " + h.getNombre());
            }
        }

        System.out.println("\n✓ La Dra. " + doctor2.getNombre() + " trabaja en:");
        for (Hospital h : new Hospital[]{hospital1, hospital2, hospital3}) {
            if (h.getDoctores().contains(doctor2)) {
                System.out.println("  • " + h.getNombre());
            }
        }

        System.out.println("\n" + "=".repeat(60));
        System.out.println("Los doctores existen independientemente de los hospitales");
        System.out.println("Un mismo doctor puede trabajar en múltiples hospitales");
        System.out.println("=".repeat(60));
    }
}