public class Main {
    public static void main(String[] args) {
        Producto a = new Producto("Sombrero solar", 24.90, 8);
        Producto b = new Producto("Paraguas con ventilador", 34.90, 5);
        a.mostrarInformacion();
        b.mostrarInformacion();
        try {
            a.setStock(-3);
        } catch (IllegalArgumentException e) {
            System.out.println(e.getMessage() + ". Se conservan " + a.getStock() + " unidades.");
        }
    }
}
