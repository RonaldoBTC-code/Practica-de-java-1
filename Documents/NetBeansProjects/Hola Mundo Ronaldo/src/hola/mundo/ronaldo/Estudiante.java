package hola.mundo.ronaldo;

public class Estudiante {
    // Atributos
    String nombre;
    String apellido;
    int cedula;

    // Métodos
    public void imprimirCedula() {
        System.out.println("La cédula del estudiante es: " + cedula);
    }

    public void imprimir() {
        System.out.println("El nombre: " + nombre + ", su apellido: " + apellido + " y su cédula: " + cedula);
    }
}