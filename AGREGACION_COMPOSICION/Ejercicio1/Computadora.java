package Ejercicio1;

public class Computadora {
    private int añoEnsamblaje;
    private Ram ram;
    private DiscoDuro discoDuro;

    public Computadora(int añoEnsamblaje, Ram ram, DiscoDuro discoDuro) {
        this.añoEnsamblaje = añoEnsamblaje;
        this.ram = ram;
        this.discoDuro = discoDuro;
    }
    public void encender() {
        System.out.println("La computadora del año " + añoEnsamblaje + " se está encendiendo...");
    }

    public void mostrar() {
        System.out.println("\n--- Datos de la Computadora ---");
        System.out.println("Año de ensamblaje: " + añoEnsamblaje);
        System.out.println(ram);
        System.out.println(discoDuro);
        System.out.println("--------------------------------");
    }

    public void modificarCapacidad(int nuevaCapacidad) {
        ram.setCapacidad(nuevaCapacidad);
        System.out.println("Capacidad de RAM modificada a: " + nuevaCapacidad + "GB");
    }

    public void modificarCapacidad(int nuevaCapacidad, boolean esDiscoDuro) {
        if (esDiscoDuro) {
            discoDuro.setCapacidad(nuevaCapacidad);
            System.out.println("Capacidad de Disco Duro modificada a: " + nuevaCapacidad + "GB");
        } else {
            ram.setCapacidad(nuevaCapacidad);
            System.out.println("Capacidad de RAM modificada a: " + nuevaCapacidad + "GB");
        }
    }

    public boolean validarRAM() {
        int capacidadRAM = ram.getCapacidad();
        boolean esValida = capacidadRAM >= 4 && capacidadRAM <= 64;

        if (esValida) {
            System.out.println("✓ La RAM es válida (" + capacidadRAM + "GB está entre 4 y 64GB)");
        } else {
            System.out.println("✗ La RAM NO es válida (" + capacidadRAM + "GB NO está entre 4 y 64GB)");
        }

        return esValida;
    }

}
