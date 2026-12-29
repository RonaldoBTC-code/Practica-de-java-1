import java.util.*;

public class Biblioteca {
    private String nombre;
    private List<Libro> libros = new ArrayList<>();

    public Biblioteca(String nombre) { this.nombre = nombre; }

    public void agregarLibro(Libro libro) {
        if (libro != null) libros.add(libro);
    }

    public List<Libro> getLibros() {
        return Collections.unmodifiableList(libros);
    }

    public int contarLibros() { return libros.size(); }

    public void mostrarDisponibles() {
        System.out.println("Disponibles en " + nombre);
        for (Libro libro : libros)
            if (libro.estaDisponible()) System.out.println(libro.getTitulo());
    }
}
