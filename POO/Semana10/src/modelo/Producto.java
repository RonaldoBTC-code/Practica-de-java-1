package modelo;

public class Producto {
    private final String nombre;
    private double precio;
    private int stock;

    public Producto(String nombre, double precio, int stock) {
        if (nombre == null || nombre.isBlank())
            throw new IllegalArgumentException("Nombre vacío");
        this.nombre = nombre.trim();
        setPrecio(precio);
        setStock(stock);
    }

    public String getNombre() { return nombre; }
    public double getPrecio() { return precio; }
    public int getStock() { return stock; }
    public void setPrecio(double precio) {
        if (!Double.isFinite(precio) || precio < 0)
            throw new IllegalArgumentException("Precio inválido");
        this.precio = precio;
    }
    public void setStock(int stock) {
        if (stock < 0) throw new IllegalArgumentException("Stock inválido");
        this.stock = stock;
    }
}
