public class Main {
    public static void main(String[] args) {
        // Creo dos productos de la tienda
        Producto sombrero = new Producto("Sombrero solar", 24.90, 8);
        Producto paraguas = new Producto("Paraguas con ventilador", 34.90, 5);

        // Muestro los datos de cada producto
        sombrero.mostrarInformacion();
        paraguas.mostrarInformacion();

        // Pruebo qué pasa si ingreso una cantidad negativa
        try {
            sombrero.setStock(-3);
        } catch (IllegalArgumentException error) {
            System.out.print(error.getMessage() + ". ");
        }

        int cantidad = sombrero.getStock();
        System.out.println("Se conservan " + cantidad + " unidades.");
    }
}
