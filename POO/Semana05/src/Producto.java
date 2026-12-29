public class Producto {

    // Atributos
    private String nombre;
    private double precio;
    private int stock;

    // Constructor
    public Producto(String nombre, double precio, int stock) {
        setNombre(nombre);
        setPrecio(precio);
        setStock(stock);
    }

    // Métodos
    public String getNombre() {
        return nombre;
    }

    public double getPrecio() {
        return precio;
    }

    public int getStock() {
        return stock;
    }

    public void setNombre(String nombre) {
        if (nombre == null || nombre.isBlank()) {
            throw new IllegalArgumentException("Falta el nombre");
        }
        this.nombre = nombre.trim();
    }

    public void setPrecio(double precio) {
        // También rechazo cantidades que no representan un número finito.
        if (precio < 0 || !Double.isFinite(precio)) {
            throw new IllegalArgumentException("Precio inválido");
        }
        this.precio = precio;
    }

    public void setStock(int stock) {
        if (stock < 0) {
            throw new IllegalArgumentException("Stock negativo");
        }
        this.stock = stock;
    }

    public void mostrarInformacion() {
        // %.2f muestra el precio con dos decimales.
        System.out.printf("%s | $%.2f | %d unidades%n", nombre, precio, stock);
    }
}
