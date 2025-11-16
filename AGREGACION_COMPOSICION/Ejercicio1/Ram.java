package Ejercicio1;

public class Ram {
    private int capacidad;
    private String marca,tipo;

    public Ram(int capacidad, String marca, String tipo ) {
        this.capacidad = capacidad;
        this.marca = marca;
        this.tipo = tipo;
    }
    public int getCapacidad() {
        return capacidad;
    }

    public void setCapacidad(int capacidad) {
        this.capacidad = capacidad;
    }
    @Override
    public String toString() {
        return "RAM ( capacidad=" + capacidad + "GB, marca='" + marca + "', tipo='" + tipo + "')";
    }


}
