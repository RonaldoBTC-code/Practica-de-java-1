package hola.mundo.ronaldo;

public class Maestro {
    // Atributos
    String nombre;
    double sueldo;
    String telefono;

    // Métodos
    public void imprimirNombre() {
        System.out.println("El nombre del maestro es: " + nombre);
    }

    public void imprimir() {
        System.out.println("Maestro: " + nombre + " | Sueldo: $" + sueldo + " | Teléfono: " + telefono);
    }
}