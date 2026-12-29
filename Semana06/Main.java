public class Main {
    public static void main(String[] args) {
        Biblioteca b = new Biblioteca("Biblioteca Central");
        Libro uno = new Libro("Huasipungo", "Jorge Icaza", 180);
        b.agregarLibro(uno);
        b.agregarLibro(new Libro("Cumandá", "Juan León Mera", 240));
        b.agregarLibro(new Libro("El Principito", "Antoine de Saint-Exupéry", 96));
        System.out.println("Total: " + b.contarLibros());
        uno.prestar();
        b.mostrarDisponibles();
        b.agregarLibro(null);
        System.out.println("Después de null: " + b.contarLibros());
        try {
            b.getLibros().add(uno);
        } catch (UnsupportedOperationException e) {
            System.out.println(e.getClass().getSimpleName() + ". Total: " + b.contarLibros());
        }
    }
}
