package Ejercicio8;

class Bailarin {
    private Persona datosPersonales;
    private Facultad facultad;
    private Fraternidad fraternidad;
    private String especialidad;
    private int aniosExperiencia;

    public Bailarin(Persona datosPersonales, Facultad facultad,
                    Fraternidad fraternidad, String especialidad, int aniosExperiencia) {
        this.datosPersonales = datosPersonales;
        this.facultad = facultad;
        this.fraternidad = fraternidad;
        this.especialidad = especialidad;
        this.aniosExperiencia = aniosExperiencia;

        facultad.agregarBailarin(this);
        fraternidad.agregarBailarin(this);
    }

    public Persona getDatosPersonales() { return datosPersonales; }
    public Facultad getFacultad() { return facultad; }
    public Fraternidad getFraternidad() { return fraternidad; }
    public String getEspecialidad() { return especialidad; }
    public int getAniosExperiencia() { return aniosExperiencia; }

    @Override
    public String toString() {
        return datosPersonales.toString() +
                "\n    Facultad: " + facultad.getNombre() +
                "\n    Fraternidad: " + fraternidad.getNombre() +
                "\n    Especialidad: " + especialidad;
    }
}