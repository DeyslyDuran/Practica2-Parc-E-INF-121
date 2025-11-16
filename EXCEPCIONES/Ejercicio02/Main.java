package Ejercicio02;
import java.io.*;
import java.util.*;
public class Main {
    public static void main(String[] args) {
        ArchivoTrabajador archivo = new ArchivoTrabajador("trabajadores.dat");

        try {

            System.out.println("=== Creando archivo ===");
            archivo.crearArchivo();

            System.out.println("\n=== Agregando trabajadores ===");
            archivo.agregarTrabajador(new Trabajador("Juan Pérez", 1001, 3500.00));
            archivo.agregarTrabajador(new Trabajador("María González", 1002, 4200.00));
            archivo.agregarTrabajador(new Trabajador("Carlos Rodríguez", 1003, 3800.00));
            archivo.agregarTrabajador(new Trabajador("Ana Martínez", 1004, 5000.00));

            archivo.mostrarTrabajadores();

            System.out.println("=== Guardando trabajadores ===");
            archivo.guardarTrabajadores();

            System.out.println("\n=== Aumentando salario ===");
            archivo.aumentarSalario(1001, 500.00, new Trabajador("Juan Pérez", 1001, 3500.00));

            System.out.println("\n=== Buscando mayor salario ===");
            archivo.buscarMayorSalario();

            System.out.println("\n=== Ordenando por salario ===");
            archivo.ordenarPorSalario();

            System.out.println("\n=== Guardando cambios ===");
            archivo.guardarTrabajadores();

        } catch (IOException e) {
            System.err.println("Error de E/S: " + e.getMessage());
        } catch (IllegalArgumentException e) {
            System.err.println("Argumento inválido: " + e.getMessage());
        } catch (IllegalStateException e) {
            System.err.println("Estado inválido: " + e.getMessage());
        } catch (NoSuchElementException e) {
            System.err.println("Elemento no encontrado: " + e.getMessage());
        } catch (Exception e) {
            System.err.println("Error inesperado: " + e.getMessage());
            e.printStackTrace();
        }

        ArchivoTrabajador archivo2 = new ArchivoTrabajador("trabajadores.dat");
        try {
            archivo2.cargarTrabajadores();
            archivo2.mostrarTrabajadores();
        } catch (IOException | ClassNotFoundException e) {
            System.err.println("Error al cargar archivo: " + e.getMessage());
        }
    }
}