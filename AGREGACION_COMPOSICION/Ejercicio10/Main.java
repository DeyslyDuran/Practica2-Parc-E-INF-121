package Ejercicio10;

public class Main {
    public static void main(String[] args) {
        System.out.println("╔════════════════════════════════════════════════════════════════════╗");
        System.out.println("║          SISTEMA DE GESTIÓN DE CHARLAS Y EVENTOS                 ║");
        System.out.println("╚════════════════════════════════════════════════════════════════════╝");

        Evento evento = new Evento("TechConf 2024");

        Speaker speaker1 = new Speaker("Juan", "Pérez", 35, "1234567",
                "Inteligencia Artificial");
        Speaker speaker2 = new Speaker("María", "González", 40, "2345678",
                "Desarrollo Web");
        Speaker speaker3 = new Speaker("Carlos", "Rodríguez", 38, "3456789",
                "Ciberseguridad");

        Participante p1 = new Participante("Ana", "López", 25, "4567890", 101);
        Participante p2 = new Participante("Pedro", "Martínez", 28, "5678901", 102);
        Participante p3 = new Participante("Lucía", "Fernández", 22, "6789012", 103);
        Participante p4 = new Participante("Roberto", "Sánchez", 30, "7890123", 104);
        Participante p5 = new Participante("Carmen", "Torres", 26, "8901234", 105);
        Participante p6 = new Participante("Diego", "Ramírez", 24, "9012345", 106);
        Participante p7 = new Participante("Laura", "Castro", 27, "1023456", 107);

        Charla charla1 = new Charla("Auditorio A", "Machine Learning Avanzado", 3, speaker1);
        charla1.agregarParticipante(p1);
        charla1.agregarParticipante(p2);
        charla1.agregarParticipante(p3);
        charla1.agregarParticipante(p4);
        charla1.agregarParticipante(p5);

        Charla charla2 = new Charla("Sala 101", "React y Next.js", 2, speaker2);
        charla2.agregarParticipante(p2);
        charla2.agregarParticipante(p3);
        charla2.agregarParticipante(p6);

        Charla charla3 = new Charla("Auditorio B", "Seguridad en la Nube", 4, speaker3);
        charla3.agregarParticipante(p1);
        charla3.agregarParticipante(p4);
        charla3.agregarParticipante(p5);
        charla3.agregarParticipante(p6);
        charla3.agregarParticipante(p7);

        Charla charla4 = new Charla("Sala 202", "Deep Learning con Python", 3, speaker1);
        charla4.agregarParticipante(p7);

        evento.agregarCharla(charla1);
        evento.agregarCharla(charla2);
        evento.agregarCharla(charla3);
        evento.agregarCharla(charla4);

        evento.mostrarResumen();

        System.out.println("\n" + "=".repeat(70));
        System.out.println("a) EDAD PROMEDIO DE LOS PARTICIPANTES");
        System.out.println("=".repeat(70));
        double edadPromedio = evento.calcularEdadPromedio();
        System.out.printf("Edad promedio: %.2f años\n", edadPromedio);

        System.out.println("\n" + "=".repeat(70));
        System.out.println("b) VERIFICAR SI PERSONA ESTÁ EN EL EVENTO");
        System.out.println("=".repeat(70));
        evento.verificarPersona("María", "González");
        evento.verificarPersona("Ana", "López");
        evento.verificarPersona("Jorge", "Méndez");

        System.out.println("\n" + "=".repeat(70));
        System.out.println("c) ELIMINAR CHARLAS DONDE SPEAKER NO PUEDE ASISTIR");
        System.out.println("=".repeat(70));
        System.out.println("Speaker Juan Pérez (CI: 1234567) no puede asistir...");
        evento.eliminarCharlasPorSpeaker("1234567");

        evento.mostrarResumen();

        System.out.println("\n" + "=".repeat(70));
        System.out.println("d) ORDENAR CHARLAS POR NÚMERO DE PARTICIPANTES");
        System.out.println("=".repeat(70));
        evento.ordenarCharlasPorParticipantes();

        System.out.println("\n" + "=".repeat(70));
        System.out.println("SISTEMA FINALIZADO EXITOSAMENTE");
        System.out.println("=".repeat(70));
    }
}
