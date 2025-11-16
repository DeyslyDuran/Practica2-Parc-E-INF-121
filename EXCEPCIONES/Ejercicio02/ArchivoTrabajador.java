package Ejercicio02;
import java.io.*;
import java.util.*;
class ArchivoTrabajador {
    private String nombreArch;
    private List<Trabajador> trabajadores;

    public ArchivoTrabajador(String nombreArch) {
        this.nombreArch = nombreArch;
        this.trabajadores = new ArrayList<>();
    }

    public void crearArchivo() throws IOException {
        File archivo = new File(nombreArch);

        if (archivo.exists()) {
            throw new IOException("El archivo '" + nombreArch + "' ya existe");
        }

        try {
            if (archivo.createNewFile()) {
                System.out.println("Archivo creado exitosamente: " + nombreArch);
            }
        } catch (IOException e) {
            throw new IOException("Error al crear el archivo: " + e.getMessage());
        }
    }

    public void guardarTrabajadores() throws IOException {
        if (trabajadores.isEmpty()) {
            throw new IllegalStateException("No hay trabajadores para guardar");
        }

        try (ObjectOutputStream oos = new ObjectOutputStream(
                new FileOutputStream(nombreArch))) {
            oos.writeObject(trabajadores);
            System.out.println("Trabajadores guardados exitosamente");
        } catch (IOException e) {
            throw new IOException("Error al guardar trabajadores: " + e.getMessage());
        }
    }

    @SuppressWarnings("unchecked")
    public void cargarTrabajadores() throws IOException, ClassNotFoundException {
        File archivo = new File(nombreArch);

        if (!archivo.exists()) {
            throw new FileNotFoundException("El archivo '" + nombreArch + "' no existe");
        }

        try (ObjectInputStream ois = new ObjectInputStream(
                new FileInputStream(nombreArch))) {
            trabajadores = (List<Trabajador>) ois.readObject();
            System.out.println("Trabajadores cargados exitosamente");
        } catch (IOException | ClassNotFoundException e) {
            throw new IOException("Error al cargar trabajadores: " + e.getMessage());
        }
    }

    public void aumentarSalario(int carnet, double aumento, Trabajador t)
            throws IllegalArgumentException, NoSuchElementException {

        if (aumento <= 0) {
            throw new IllegalArgumentException("El aumento debe ser mayor a 0");
        }

        if (t == null) {
            throw new IllegalArgumentException("El trabajador no puede ser nulo");
        }

        boolean encontrado = false;
        for (Trabajador trabajador : trabajadores) {
            if (trabajador.getCarnet() == carnet) {
                double nuevoSalario = trabajador.getSalario() + aumento;
                trabajador.setSalario(nuevoSalario);
                System.out.println("Salario aumentado. Nuevo salario: " + nuevoSalario);
                encontrado = true;
                break;
            }
        }

        if (!encontrado) {
            throw new NoSuchElementException("No se encontró trabajador con carnet: " + carnet);
        }
    }

    public Trabajador buscarMayorSalario() throws IllegalStateException {
        if (trabajadores.isEmpty()) {
            throw new IllegalStateException("No hay trabajadores en la lista");
        }

        Trabajador mayorSalario = trabajadores.get(0);
        for (Trabajador t : trabajadores) {
            if (t.getSalario() > mayorSalario.getSalario()) {
                mayorSalario = t;
            }
        }

        System.out.println("Trabajador con mayor salario: " + mayorSalario);
        return mayorSalario;
    }

    public void ordenarPorSalario() throws IllegalStateException {
        if (trabajadores.isEmpty()) {
            throw new IllegalStateException("No hay trabajadores para ordenar");
        }

        Collections.sort(trabajadores, new Comparator<Trabajador>() {
            @Override
            public int compare(Trabajador t1, Trabajador t2) {
                return Double.compare(t1.getSalario(), t2.getSalario());
            }
        });

        System.out.println("Trabajadores ordenados por salario:");
        for (Trabajador t : trabajadores) {
            System.out.println(t);
        }
    }

    public void agregarTrabajador(Trabajador t) throws IllegalArgumentException {
        if (t == null) {
            throw new IllegalArgumentException("El trabajador no puede ser nulo");
        }

        for (Trabajador trabajador : trabajadores) {
            if (trabajador.getCarnet() == t.getCarnet()) {
                throw new IllegalArgumentException("Ya existe un trabajador con el carnet: " + t.getCarnet());
            }
        }

        trabajadores.add(t);
        System.out.println("Trabajador agregado: " + t);
    }

    public void mostrarTrabajadores() {
        if (trabajadores.isEmpty()) {
            System.out.println("No hay trabajadores registrados");
            return;
        }

        System.out.println("\n=== Lista de Trabajadores ===");
        for (Trabajador t : trabajadores) {
            System.out.println(t);
        }
        System.out.println("=============================\n");
    }
}
