package Ejercicio4;

class Ropero {
    private String material;
    private Ropa[] ropas;
    private int nroRopas;
    private static final int MAX_ROPAS = 20;

    public Ropero(String material) {
        this.material = material;
        this.ropas = new Ropa[MAX_ROPAS];
        this.nroRopas = 0;
    }

    public int adicionarPrendas(Ropa[] prendasNuevas) {
        int prendasAgregadas = 0;
        System.out.println("\n>>> ADICIONANDO PRENDAS <<<");
        for (Ropa prenda : prendasNuevas) {
            if (prenda == null) continue;
            if (nroRopas < MAX_ROPAS) {
                ropas[nroRopas] = prenda;
                nroRopas++;
                prendasAgregadas++;
                System.out.println("✓ Prenda adicionada: " + prenda);
            } else {
                System.out.println("✗ Ropero lleno. No se pudo adicionar: " + prenda);
                break;
            }
        }
        System.out.println("\nTotal adicionadas: " + prendasAgregadas);
        System.out.println("Total en ropero: " + nroRopas + "/" + MAX_ROPAS);

        return prendasAgregadas;
    }

    public int eliminarPorCriterio(String materialEliminar, String tipoEliminar) {
        if (materialEliminar == null && tipoEliminar == null) {
            System.out.println("Debe especificar al menos un criterio");
            return 0;
        }
        Ropa[] nuevasRopas = new Ropa[MAX_ROPAS];
        int nuevoNroRopas = 0;
        int eliminadas = 0;
        System.out.println("\n--- ELIMINACIÓN ---");
        if (materialEliminar != null) {
            System.out.println("Material: " + materialEliminar);
        }
        if (tipoEliminar != null) {
            System.out.println("Tipo: " + tipoEliminar);
        }
        System.out.println("Prendas eliminadas:");

        for (int i = 0; i < nroRopas; i++) {
            Ropa prenda = ropas[i];
            boolean eliminar = false;
            if (materialEliminar != null && prenda.getMaterial().equals(materialEliminar)) {
                eliminar = true;
            }
            if (tipoEliminar != null && prenda.getTipo().equals(tipoEliminar)) {
                eliminar = true;
            }
            if (eliminar) {
                System.out.println("  • " + prenda);
                eliminadas++;
            } else {
                nuevasRopas[nuevoNroRopas] = prenda;
                nuevoNroRopas++;
            }
        }
        ropas = nuevasRopas;
        nroRopas = nuevoNroRopas;

        System.out.println("Total eliminadas: " + eliminadas);
        return eliminadas;
    }
    public void mostrarPorCriterio(String materialBuscar, String tipoBuscar) {
        System.out.println("\n--- BÚSQUEDA ---");
        if (materialBuscar != null) {
            System.out.println("Material: " + materialBuscar);
        }
        if (tipoBuscar != null) {
            System.out.println("Tipo: " + tipoBuscar);
        }
        int encontradas = 0;
        System.out.println("Prendas encontradas:");
        for (int i = 0; i < nroRopas; i++) {
            Ropa prenda = ropas[i];
            boolean cumple = true;
            if (materialBuscar != null && !prenda.getMaterial().equals(materialBuscar)) {
                cumple = false;
            }
            if (tipoBuscar != null && !prenda.getTipo().equals(tipoBuscar)) {
                cumple = false;
            }
            if (cumple) {
                System.out.println("  • " + prenda);
                encontradas++;
            }
        }
        if (encontradas == 0) {
            System.out.println("  (ninguna)");
        }
        System.out.println("Total encontradas: " + encontradas);
    }

    public void mostrarTodas() {
        System.out.println("\n=== ROPERO DE " + material.toUpperCase() + " ===");
        System.out.println("Prendas: " + nroRopas + "/" + MAX_ROPAS);
        if (nroRopas > 0) {
            for (int i = 0; i < nroRopas; i++) {
                System.out.println((i + 1) + ". " + ropas[i]);
            }
        } else {
            System.out.println("(vacío)");
        }
    }
    public String getMaterial() {
        return material;
    }
    public int getNroRopas() {
        return nroRopas;
    }
}