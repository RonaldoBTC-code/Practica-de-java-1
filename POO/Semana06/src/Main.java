public class Main {
    public static void main(String[] args) {
        // Creo la biblioteca y los tres libros
        Biblioteca biblioteca = new Biblioteca("Biblioteca Central");
        Libro libro1 = new Libro("Huasipungo", "Jorge Icaza", 180);
        Libro libro2 = new Libro("Cumandá", "Juan León Mera", 240);
        Libro libro3 = new Libro("El Principito", "Antoine de Saint-Exupéry", 96);

        // Agrego los libros a la biblioteca
        biblioteca.agregarLibro(libro1);
        biblioteca.agregarLibro(libro2);
        biblioteca.agregarLibro(libro3);
        System.out.println("Total: " + biblioteca.contarLibros());

        // Presto el primer libro y consulto cuáles quedan disponibles
        libro1.prestar();
        biblioteca.mostrarDisponibles();

        // Un libro sin datos no debe aumentar el total
        biblioteca.agregarLibro(null);
        System.out.println("Después de null: " + biblioteca.contarLibros());

        // La lista que devuelve getLibros es solo de lectura
        try {
            biblioteca.getLibros().add(libro1);
        } catch (UnsupportedOperationException error) {
            // Muestro el nombre del error que se produjo
            System.out.print(error.getClass().getSimpleName() + ". ");
            System.out.println("Total: " + biblioteca.contarLibros());
        }
    }
}
