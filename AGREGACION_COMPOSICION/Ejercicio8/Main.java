package Ejercicio8;
import java.time.LocalDate;

public class Main {
    public static void main(String[] args) {
        System.out.println("╔════════════════════════════════════════════════════════════════════╗");
        System.out.println("║     SISTEMA DE GESTIÓN - ENTRADA UNIVERSITARIA 2024              ║");
        System.out.println("╚════════════════════════════════════════════════════════════════════╝");

        SistemaEntradaUniversitaria sistema = new SistemaEntradaUniversitaria();

        Persona encargado1 = new Persona("7654321", "Carlos Mendoza",
                LocalDate.of(1995, 5, 15),
                "78945612", "Av. 16 de Julio #234");

        Persona encargado2 = new Persona("8765432", "Ana Rojas",
                LocalDate.of(1996, 8, 22),
                "72345678", "Calle Comercio #567");

        Fraternidad fraternidad1 = new Fraternidad("Tinkus de la UMSA", "Rojo y Negro",
                encargado1, 2010);
        Fraternidad fraternidad2 = new Fraternidad("Morenada Central", "Azul y Dorado",
                encargado2, 2008);

        sistema.agregarFraternidad(fraternidad1);
        sistema.agregarFraternidad(fraternidad2);

        Facultad ingenieria = new Facultad("ING", "Ingeniería", "Edificio Nuevo");
        Facultad medicina = new Facultad("MED", "Medicina", "Edificio Central");

        sistema.agregarFacultad(ingenieria);
        sistema.agregarFacultad(medicina);

        System.out.println("\n--- REGISTRANDO BAILARINES ---\n");

        Persona p1 = new Persona("12345678", "Juan Pérez López",
                LocalDate.of(2002, 3, 10), "71234567", "Zona Sur #123");
        sistema.registrarBailarin(p1, ingenieria, fraternidad1, "Tinku", 3);

        Persona p2 = new Persona("23456789", "María García Flores",
                LocalDate.of(2001, 7, 25), "72345678", "Sopocachi #456");
        sistema.registrarBailarin(p2, medicina, fraternidad1, "Tinku", 2);

        Persona p3 = new Persona("34567890", "Pedro Mamani Quispe",
                LocalDate.of(2003, 11, 5), "73456789", "El Alto #789");
        sistema.registrarBailarin(p3, ingenieria, fraternidad2, "Morenada", 4);

        Persona p4 = new Persona("45678901", "Lucía Fernández Cruz",
                LocalDate.of(2002, 9, 18), "74567890", "Miraflores #321");
        sistema.registrarBailarin(p4, medicina, fraternidad2, "Morenada", 3);

        Persona p5 = new Persona("56789012", "Roberto Choque Nina",
                LocalDate.of(2001, 12, 30), "75678901", "Villa Fátima #654");
        sistema.registrarBailarin(p5, ingenieria, fraternidad1, "Tinku", 5);

        System.out.println("\n--- INTENTANDO REGISTRAR DUPLICADO ---\n");
        sistema.registrarBailarin(p1, medicina, fraternidad2, "Morenada", 1);

        sistema.mostrarTodosBailarines();

        sistema.mostrarFraternidades();

        sistema.mostrarEdadesParticipantes();

        sistema.verificarDuplicados();

        sistema.mostrarBailarinesPorFraternidad("Tinkus de la UMSA");
        sistema.mostrarBailarinesPorFraternidad("Morenada Central");


        sistema.mostrarBailarinesPorFacultad("Ingeniería");
        sistema.mostrarBailarinesPorFacultad("Medicina");

        System.out.println("\n" + "=".repeat(70));
        System.out.println("SISTEMA FINALIZADO EXITOSAMENTE");
        System.out.println("=".repeat(70));
    }
}
