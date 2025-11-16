package Ejercicio8;
import java.time.LocalDate;
import java.time.Period;
import java.util.ArrayList;
import java.util.List;
class Persona {
    private String ci;
    private String nombreCompleto;
    private LocalDate fechaNacimiento;
    private String telefono;
    private String direccion;

    public Persona(String ci, String nombreCompleto, LocalDate fechaNacimiento,
                   String telefono, String direccion) {
        this.ci = ci;
        this.nombreCompleto = nombreCompleto;
        this.fechaNacimiento = fechaNacimiento;
        this.telefono = telefono;
        this.direccion = direccion;
    }

    public int calcularEdad() {
        return Period.between(fechaNacimiento, LocalDate.now()).getYears();
    }

    public String getCi() { return ci; }
    public String getNombreCompleto() { return nombreCompleto; }
    public LocalDate getFechaNacimiento() { return fechaNacimiento; }
    public String getTelefono() { return telefono; }
    public String getDireccion() { return direccion; }

    @Override
    public String toString() {
        return nombreCompleto + " (CI: " + ci + ", Edad: " + calcularEdad() + " años)";
    }
}
