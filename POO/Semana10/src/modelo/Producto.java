package modelo;

public class Producto {

    // Atributos
    private final String nombre;
    private double precio;
    private int stock;

    // Constructor
    public Producto(String nombre, double precio, int stock) {
        if (nombre == null || nombre.isBlank()) {
            throw new IllegalArgumentException("Nombre vacío");
        }
        this.nombre = nombre.trim();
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

    public void setPrecio(double precio) {
        // También rechazo cantidades que no representan un número finito.
        if (precio < 0 || !Double.isFinite(precio)) {
            throw new IllegalArgumentException("Precio inválido");
        }
        this.precio = precio;
    }
    public void setStock(int stock) {
        if (stock < 0) {
            throw new IllegalArgumentException("Stock inválido");
        }
        this.stock = stock;
    }
}
