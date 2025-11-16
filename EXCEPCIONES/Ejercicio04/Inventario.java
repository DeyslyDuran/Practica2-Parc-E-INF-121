package Ejercicio04;
import java.util.ArrayList;
class Inventario {
    private ArrayList<Producto> productos;

    public Inventario() {
        productos = new ArrayList<>();
    }

    public void agregarProducto(Producto p) throws IllegalArgumentException {

        if (p.getPrecio() < 0) {
            throw new IllegalArgumentException("El precio no puede ser negativo");
        }

        if (p.getStock() < 0) {
            throw new IllegalArgumentException("El stock no puede ser negativo");
        }

        for (Producto producto : productos) {
            if (producto.getCodigo().equals(p.getCodigo())) {
                throw new IllegalArgumentException("El código '" + p.getCodigo() + "' ya existe en el inventario");
            }
        }

        productos.add(p);
        System.out.println("Producto agregado exitosamente: " + p.getNombre());
    }

    public Producto buscarProducto(String codigo) throws ProductoNoEncontradoException {
        for (Producto producto : productos) {
            if (producto.getCodigo().equals(codigo)) {
                return producto;
            }
        }
        throw new ProductoNoEncontradoException("Producto con código '" + codigo + "' no encontrado");
    }

    public void venderProducto(String codigo, int cantidad) throws ProductoNoEncontradoException, StockInsuficienteException {

        Producto producto = buscarProducto(codigo);

        if (producto.getStock() < cantidad) {
            throw new StockInsuficienteException("Stock insuficiente. Disponible: " + producto.getStock() + ", Solicitado: " + cantidad);
        }

        producto.setStock(producto.getStock() - cantidad);
        System.out.println("Venta realizada: " + cantidad + " unidad(es) de " + producto.getNombre());
        System.out.println("Stock restante: " + producto.getStock());
    }

    public void listarProductos() {
        if (productos.isEmpty()) {
            System.out.println("El inventario está vacío");
        } else {
            System.out.println("\n=== INVENTARIO ===");
            for (Producto p : productos) {
                System.out.println(p);
            }
        }
    }
}
