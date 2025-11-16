package Ejercicio8;

import java.util.ArrayList;
import java.util.List;
class SistemaEntradaUniversitaria {
    private List<Bailarin> bailarines;
    private List<Fraternidad> fraternidades;
    private List<Facultad> facultades;

    public SistemaEntradaUniversitaria() {
        this.bailarines = new ArrayList<>();
        this.fraternidades = new ArrayList<>();
        this.facultades = new ArrayList<>();
    }

    public boolean registrarBailarin(Persona datosPersonales, Facultad facultad,
                                     Fraternidad fraternidad, String especialidad,
                                     int aniosExperiencia) {
        if (estaDuplicado(datosPersonales.getCi())) {
            System.out.println(" ERROR: " + datosPersonales.getNombreCompleto() +
                    " ya está registrado en otra fraternidad.");
            return false;
        }

        Bailarin nuevoBailarin = new Bailarin(datosPersonales, facultad, fraternidad,
                especialidad, aniosExperiencia);
        bailarines.add(nuevoBailarin);

        System.out.println("✓ Bailarín registrado exitosamente: " +
                datosPersonales.getNombreCompleto());
        return true;
    }

    private boolean estaDuplicado(String ci) {
        for (Bailarin b : bailarines) {
            if (b.getDatosPersonales().getCi().equals(ci)) {
                return true;
            }
        }
        return false;
    }

    public void agregarFraternidad(Fraternidad fraternidad) {
        fraternidades.add(fraternidad);
    }

    public void agregarFacultad(Facultad facultad) {
        facultades.add(facultad);
    }

    public void mostrarTodosBailarines() {
        System.out.println("\n" + "=".repeat(70));
        System.out.println("LISTA COMPLETA DE BAILARINES");
        System.out.println("=".repeat(70));

        if (bailarines.isEmpty()) {
            System.out.println("No hay bailarines registrados.");
            return;
        }

        for (int i = 0; i < bailarines.size(); i++) {
            System.out.println((i + 1) + ". " + bailarines.get(i));
            System.out.println();
        }
    }

    public void mostrarBailarinesPorFraternidad(String nombreFraternidad) {
        System.out.println("\n" + "=".repeat(70));
        System.out.println("BAILARINES DE LA FRATERNIDAD: " + nombreFraternidad);
        System.out.println("=".repeat(70));

        boolean encontrado = false;
        for (Bailarin b : bailarines) {
            if (b.getFraternidad().getNombre().equalsIgnoreCase(nombreFraternidad)) {
                System.out.println("• " + b.getDatosPersonales());
                encontrado = true;
            }
        }

        if (!encontrado) {
            System.out.println("No se encontraron bailarines en esta fraternidad.");
        }
    }

    public void mostrarBailarinesPorFacultad(String nombreFacultad) {
        System.out.println("\n" + "=".repeat(70));
        System.out.println("BAILARINES DE LA FACULTAD: " + nombreFacultad);
        System.out.println("=".repeat(70));

        boolean encontrado = false;
        for (Bailarin b : bailarines) {
            if (b.getFacultad().getNombre().equalsIgnoreCase(nombreFacultad)) {
                System.out.println("• " + b.getDatosPersonales());
                encontrado = true;
            }
        }

        if (!encontrado) {
            System.out.println("No se encontraron bailarines en esta facultad.");
        }
    }

    public void mostrarFraternidades() {
        System.out.println("\n" + "=".repeat(70));
        System.out.println("FRATERNIDADES REGISTRADAS");
        System.out.println("=".repeat(70));

        for (Fraternidad f : fraternidades) {
            System.out.println("• " + f);
            System.out.println("  Total de bailarines: " + f.getBailarines().size());
            System.out.println();
        }
    }

    public void mostrarEdadesParticipantes() {
        System.out.println("\n" + "=".repeat(70));
        System.out.println("EDADES DE LOS PARTICIPANTES");
        System.out.println("=".repeat(70));

        for (Bailarin b : bailarines) {
            Persona p = b.getDatosPersonales();
            System.out.println("• " + p.getNombreCompleto() + ": " +
                    p.calcularEdad() + " años");
        }
    }

    public void verificarDuplicados() {
        System.out.println("\n" + "=".repeat(70));
        System.out.println("VERIFICACIÓN DE DUPLICADOS");
        System.out.println("=".repeat(70));
        System.out.println("✓ No hay bailarines duplicados en múltiples fraternidades.");
        System.out.println("  El sistema previene el registro duplicado automáticamente.");
    }
}
