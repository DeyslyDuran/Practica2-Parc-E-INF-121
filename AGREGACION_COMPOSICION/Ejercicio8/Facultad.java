package Ejercicio8;

import java.util.ArrayList;
import java.util.List;
class Facultad {
    private String codigo;
    private String nombre;
    private String edificio;
    private List<Bailarin> bailarines;

    public Facultad(String codigo, String nombre, String edificio) {
        this.codigo = codigo;
        this.nombre = nombre;
        this.edificio = edificio;
        this.bailarines = new ArrayList<>();
    }

    public void agregarBailarin(Bailarin bailarin) {
        if (!bailarines.contains(bailarin)) {
            bailarines.add(bailarin);
        }
    }

    public String getCodigo() { return codigo; }
    public String getNombre() { return nombre; }
    public String getEdificio() { return edificio; }
    public List<Bailarin> getBailarines() { return bailarines; }

    @Override
    public String toString() {
        return nombre + " (" + codigo + ")";
    }
}