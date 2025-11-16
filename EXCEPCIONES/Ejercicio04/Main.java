package Ejercicio04;

import java.util.ArrayList;

public class Main {
    public static void main(String[] args) {
        Inventario inventario = new Inventario();

        System.out.println("=== SISTEMA DE INVENTARIO ===\n");

        try {
            System.out.println("1. Agregando productos válidos:");
            inventario.agregarProducto(new Producto("P001", "Laptop", 1500.00, 10));
            inventario.agregarProducto(new Producto("P002", "Mouse", 25.50, 50));
            inventario.agregarProducto(new Producto("P003", "Teclado", 45.00, 30));
        } catch (IllegalArgumentException e) {
            System.out.println("Error: " + e.getMessage());
        }

        try {
            System.out.println("\n2. Intentando agregar producto con código duplicado:");
            inventario.agregarProducto(new Producto("P001", "Tablet", 800.00, 5));
        } catch (IllegalArgumentException e) {
            System.out.println("Error capturado: " + e.getMessage());
        }
        try {
            System.out.println("\n3. Intentando agregar producto con precio negativo:");
            inventario.agregarProducto(new Producto("P004", "Monitor", -200.00, 15));
        } catch (IllegalArgumentException e) {
            System.out.println("Error capturado: " + e.getMessage());
        }

        try {
            System.out.println("\n4. Intentando agregar producto con stock negativo:");
            inventario.agregarProducto(new Producto("P005", "Webcam", 80.00, -5));
        } catch (IllegalArgumentException e) {
            System.out.println("Error capturado: " + e.getMessage());
        }

        try {
            System.out.println("\n5. Buscando producto existente (P002):");
            Producto p = inventario.buscarProducto("P002");
            System.out.println("Producto encontrado: " + p);
        } catch (ProductoNoEncontradoException e) {
            System.out.println("Error: " + e.getMessage());
        }

        try {
            System.out.println("\n6. Buscando producto inexistente (P999):");
            Producto p = inventario.buscarProducto("P999");
            System.out.println("Producto encontrado: " + p);
        } catch (ProductoNoEncontradoException e) {
            System.out.println("Error capturado: " + e.getMessage());
        }

        try {
            System.out.println("\n7. Vendiendo 5 unidades de P002:");
            inventario.venderProducto("P002", 5);
        } catch (ProductoNoEncontradoException | StockInsuficienteException e) {
            System.out.println("Error: " + e.getMessage());
        }

        try {
            System.out.println("\n8. Intentando vender 100 unidades de P003:");
            inventario.venderProducto("P003", 100);
        } catch (ProductoNoEncontradoException | StockInsuficienteException e) {
            System.out.println("Error capturado: " + e.getMessage());
        }

        try {
            System.out.println("\n9. Intentando vender producto inexistente (P999):");
            inventario.venderProducto("P999", 1);
        } catch (ProductoNoEncontradoException | StockInsuficienteException e) {
            System.out.println("Error capturado: " + e.getMessage());
        }

        System.out.println("\n10. Listado final del inventario:");
        inventario.listarProductos();
    }
}
