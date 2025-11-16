package Ejercicio1;

public class Main {
    public static void main(String[] args) {

        Ram ram1 = new Ram(8, "Kingston", "DDR4");
        DiscoDuro disco1 = new DiscoDuro(500, "Seagate", "ST500DM002");
        Computadora comp1 = new Computadora(2020, ram1, disco1);

        Computadora comp2 = new Computadora(2022,
                new Ram(16, "Corsair", "DDR4"),
                new DiscoDuro(1000, "Western Digital", "WD10EZEX")
        );


        int año3 = 2024;
        int capacidadRAM3 = 32;
        String marcaRAM3 = "G.Skill";
        String tipoRAM3 = "DDR5";
        int capacidadDisco3 = 2000;
        String marcaDisco3 = "Samsung";
        String modeloDisco3 = "870 EVO";

        Ram ram3 = new Ram(capacidadRAM3, marcaRAM3, tipoRAM3);
        DiscoDuro disco3 = new DiscoDuro(capacidadDisco3, marcaDisco3, modeloDisco3);
        Computadora comp3 = new Computadora(año3, ram3, disco3);


        System.out.println("========== COMPUTADORA 1 ==========");
        comp1.encender();
        comp1.mostrar();
        comp1.validarRAM();

        System.out.println("\n========== COMPUTADORA 2 ==========");
        comp2.encender();
        comp2.mostrar();
        comp2.validarRAM();
        comp2.modificarCapacidad(12);
        comp2.modificarCapacidad(1500, true);
        comp2.mostrar();

        System.out.println("\n========== COMPUTADORA 3 ==========");
        comp3.encender();
        comp3.mostrar();
        comp3.validarRAM();


        System.out.println("\n========== PRUEBA: RAM INVÁLIDA ==========");
        Ram ramInvalida = new Ram(2, "NoName", "DDR3");
        DiscoDuro discoTest = new DiscoDuro(250, "Test", "Model-X");
        Computadora compTest = new Computadora(2015, ramInvalida, discoTest);
        compTest.mostrar();
        compTest.validarRAM();
    }
}
