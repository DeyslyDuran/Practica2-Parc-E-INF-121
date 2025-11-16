package Ejercicio12;
import java.util.ArrayList;
import java.util.List;
class Hospital {
    private String nombre;
    private List<Doctor> doctores;

    public Hospital(String nombre) {
        this.nombre = nombre;
        this.doctores = new ArrayList<>();
    }

    public void asignarDoctor(Doctor doctor) {
        if (!doctores.contains(doctor)) {
            doctores.add(doctor);
            System.out.println("✓ Doctor asignado: " + doctor.getNombre() +
                    " → " + this.nombre);
        } else {
            System.out.println("⚠ El doctor " + doctor.getNombre() +
                    " ya está asignado a " + this.nombre);
        }
    }

    public void mostrarDoctores() {
        System.out.println("\n" + "=".repeat(60));
        System.out.println("HOSPITAL: " + nombre);
        System.out.println("=".repeat(60));

        if (doctores.isEmpty()) {
            System.out.println("No hay doctores asignados a este hospital.");
        } else {
            System.out.println("Doctores (" + doctores.size() + "):");
            for (int i = 0; i < doctores.size(); i++) {
                System.out.println("  " + (i + 1) + ". " + doctores.get(i));
            }
        }
    }

    public String getNombre() {
        return nombre;
    }

    public List<Doctor> getDoctores() {
        return doctores;
    }
}
