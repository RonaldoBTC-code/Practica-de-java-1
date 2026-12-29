import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Biblioteca {

    // Atributos
    private String nombre;
    private List<Libro> libros = new ArrayList<>();

    // Constructor
    public Biblioteca(String nombre) {
        this.nombre = nombre;
    }

    // Métodos
    public void agregarLibro(Libro libro) {
        if (libro != null) {
            libros.add(libro);
        }
    }

    public List<Libro> getLibros() {
        // Se pueden consultar los libros sin cambiar la lista desde afuera.
        return Collections.unmodifiableList(libros);
    }

    public int contarLibros() {
        return libros.size();
    }

    public void mostrarDisponibles() {
        System.out.println("Disponibles en " + nombre);
        for (Libro libro : libros) {
            if (libro.estaDisponible()) {
                System.out.println(libro.getTitulo());
            }
        }
    }
}
