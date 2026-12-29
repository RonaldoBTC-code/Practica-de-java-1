public class Libro {
    private String titulo;
    private String autor;
    private int paginas;
    private boolean disponible = true;

    public Libro(String titulo, String autor, int paginas) {
        this.titulo = titulo;
        this.autor = autor;
        this.paginas = paginas;
    }

    public String getTitulo() { return titulo; }
    public boolean estaDisponible() { return disponible; }
    public void prestar() { disponible = false; }
}
