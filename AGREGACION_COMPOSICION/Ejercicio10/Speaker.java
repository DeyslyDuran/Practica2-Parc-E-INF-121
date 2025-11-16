package Ejercicio10;

class Speaker extends Persona {
    private String especialidad;

    public Speaker(String nombre, String apellido, int edad, String ci, String especialidad) {
        super(nombre, apellido, edad, ci);
        this.especialidad = especialidad;
    }

    public String getEspecialidad() { return especialidad; }

    @Override
    public String toString() {
        return super.toString() + " - Especialidad: " + especialidad;
    }
}