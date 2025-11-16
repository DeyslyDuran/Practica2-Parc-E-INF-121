package Ejercicio8;

import java.util.ArrayList;
import java.util.List;
class Fraternidad {
    private String nombre;
    private String colorRepresentativo;
    private Persona encargado;
    private int anioFundacion;
    private List<Bailarin> bailarines;

    public Fraternidad(String nombre, String colorRepresentativo,
                       Persona encargado, int anioFundacion) {
        this.nombre = nombre;
        this.colorRepresentativo = colorRepresentativo;
        this.encargado = encargado;
        this.anioFundacion = anioFundacion;
        this.bailarines = new ArrayList<>();
    }

    public void agregarBailarin(Bailarin bailarin) {
        if (!bailarines.contains(bailarin)) {
            bailarines.add(bailarin);
        }
    }

    public String getNombre() { return nombre; }
    public String getColorRepresentativo() { return colorRepresentativo; }
    public Persona getEncargado() { return encargado; }
    public int getAnioFundacion() { return anioFundacion; }
    public List<Bailarin> getBailarines() { return bailarines; }

    @Override
    public String toString() {
        return nombre + " (Color: " + colorRepresentativo +
                ", Encargado: " + encargado.getNombreCompleto() + ")";
    }
}
