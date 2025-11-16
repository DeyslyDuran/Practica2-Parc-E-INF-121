package Ejercicio4;

public class Main {
    public static void main(String[] args) {
        System.out.println("==================================================");
        System.out.println("DEMO: SISTEMA DE GESTIÓN DE ROPERO");
        System.out.println("==================================================");

        Ropero miRopero = new Ropero("madera");

        Ropa[] nuevasPrendas = {
                new Ropa("camisa", "algodón"),
                new Ropa("pantalón", "jean"),
                new Ropa("camisa", "seda"),
                new Ropa("chaqueta", "cuero"),
                new Ropa("pantalón", "algodón"),
                new Ropa("vestido", "seda"),
                new Ropa("suéter", "lana")
        };

        miRopero.adicionarPrendas(nuevasPrendas);
        miRopero.mostrarTodas();

        System.out.println("\n>>> MOSTRAR PRENDAS <<<");
        miRopero.mostrarPorCriterio("algodón", null);
        miRopero.mostrarPorCriterio(null, "camisa");
        miRopero.mostrarPorCriterio("seda", "camisa");

        System.out.println("\n>>> ELIMINAR PRENDAS <<<");
        miRopero.eliminarPorCriterio("cuero", null);
        miRopero.mostrarTodas();

        miRopero.eliminarPorCriterio(null, "pantalón");
        miRopero.mostrarTodas();


        System.out.println("\n>>> ELIMINAR POR MATERIAL O TIPO <<<");
        miRopero.eliminarPorCriterio("lana", "vestido");
        miRopero.mostrarTodas();
    }
}
