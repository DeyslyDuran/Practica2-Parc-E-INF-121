package Ejercicio10;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;
class Evento {
    private String nombre;
    private int nc;
    private List<Charla> charlas;

    public Evento(String nombre) {
        this.nombre = nombre;
        this.charlas = new ArrayList<>();
        this.nc = 0;
    }

    public void agregarCharla(Charla charla) {
        charlas.add(charla);
        nc = charlas.size();
    }

    public void removerCharla(Charla charla) {
        charlas.remove(charla);
        nc = charlas.size();
    }

    public String getNombre() { return nombre; }
    public int getNc() { return nc; }
    public List<Charla> getCharlas() { return charlas; }

    public double calcularEdadPromedio() {
        int totalParticipantes = 0;
        int sumaEdades = 0;

        for (Charla charla : charlas) {
            for (Participante p : charla.getParticipantes()) {
                sumaEdades += p.getEdad();
                totalParticipantes++;
            }
        }

        if (totalParticipantes == 0) {
            return 0;
        }

        return (double) sumaEdades / totalParticipantes;
    }

    public boolean verificarPersona(String nombre, String apellido) {
        for (Charla charla : charlas) {
            Speaker speaker = charla.getSpeaker();
            if (speaker.getNombre().equalsIgnoreCase(nombre) &&
                    speaker.getApellido().equalsIgnoreCase(apellido)) {
                System.out.println("✓ " + nombre + " " + apellido +
                        " SÍ está en el evento como SPEAKER en la charla: " +
                        charla.getNombreCharla());
                return true;
            }
        }

        for (Charla charla : charlas) {
            for (Participante p : charla.getParticipantes()) {
                if (p.getNombre().equalsIgnoreCase(nombre) &&
                        p.getApellido().equalsIgnoreCase(apellido)) {
                    System.out.println("✓ " + nombre + " " + apellido +
                            " SÍ está en el evento como PARTICIPANTE en la charla: " +
                            charla.getNombreCharla());
                    return true;
                }
            }
        }

        System.out.println("✗ " + nombre + " " + apellido +
                " NO está en ninguna charla del evento.");
        return false;
    }

    public void eliminarCharlasPorSpeaker(String ciSpeaker) {
        List<Charla> charlasAEliminar = new ArrayList<>();

        System.out.println("\n--- Eliminando charlas del speaker con CI: " + ciSpeaker + " ---");

        for (Charla charla : charlas) {
            if (charla.getSpeaker().getCi().equals(ciSpeaker)) {
                System.out.println("✗ Eliminando charla: " + charla.getNombreCharla() +
                        " (Speaker: " + charla.getSpeaker().getNombreCompleto() + ")");
                charlasAEliminar.add(charla);
            }
        }

        for (Charla charla : charlasAEliminar) {
            removerCharla(charla);
        }

        if (charlasAEliminar.isEmpty()) {
            System.out.println("No se encontraron charlas con ese speaker.");
        } else {
            System.out.println("Total de charlas eliminadas: " + charlasAEliminar.size());
        }
    }

    public void ordenarCharlasPorParticipantes() {
        Collections.sort(charlas, new Comparator<Charla>() {
            @Override
            public int compare(Charla c1, Charla c2) {
                return Integer.compare(c2.getCantidadParticipantes(),
                        c1.getCantidadParticipantes());
            }
        });

        System.out.println("\n--- Charlas ordenadas por número de participantes (descendente) ---");
        for (int i = 0; i < charlas.size(); i++) {
            Charla c = charlas.get(i);
            System.out.println((i + 1) + ". " + c.getNombreCharla() +
                    " - Participantes: " + c.getCantidadParticipantes());
        }
    }

    public void mostrarResumen() {
        System.out.println("\n" + "=".repeat(70));
        System.out.println("EVENTO: " + nombre);
        System.out.println("=".repeat(70));
        System.out.println("Total de charlas: " + nc);

        for (int i = 0; i < charlas.size(); i++) {
            System.out.println("\n" + (i + 1) + ". " + charlas.get(i));
        }
    }
}