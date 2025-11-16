package Ejercicio10;

class Persona {
    private String nombre;
    private String apellido;
    private int edad;
    private String ci;

    public Persona(String nombre, String apellido, int edad, String ci) {
        this.nombre = nombre;
        this.apellido = apellido;
        this.edad = edad;
        this.ci = ci;
    }

    public String getNombre() { return nombre; }
    public String getApellido() { return apellido; }
    public int getEdad() { return edad; }
    public String getCi() { return ci; }

    public String getNombreCompleto() {
        return nombre + " " + apellido;
    }

    @Override
    public String toString() {
        return getNombreCompleto() + " (CI: " + ci + ", Edad: " + edad + ")";
    }
}