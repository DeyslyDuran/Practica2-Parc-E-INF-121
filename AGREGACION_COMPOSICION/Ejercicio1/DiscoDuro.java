package Ejercicio1;

public class DiscoDuro {
    private int capacidad;
    private String marca, modelo;

    public DiscoDuro(int capacidad, String marca, String modelo) {
        this.capacidad = capacidad;
        this.marca = marca;
        this.modelo = modelo;
    }
    public int getCapacidad() {
        return capacidad;
    }

    public void setCapacidad(int capacidad) {
        this.capacidad = capacidad;
    }

    public String getMarca() {
        return marca;
    }

    public String getModelo() {
        return modelo;
    }

    @Override
    public String toString() {
        return "DiscoDuro ( capacidad=" + capacidad + "GB, marca='" + marca + "', modelo='" + modelo + "')";
    }
}
