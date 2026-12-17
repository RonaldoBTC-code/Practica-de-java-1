package hola.mundo.ronaldo;

public class Estudiante {
    // Atributos
    String nombre;
    String apellido;
    int cedula;

    // Constructores
    Estudiante() {
    }

    Estudiante(String nombre, String apellido) {
        this.nombre = nombre;
        this.apellido = apellido;
    }

    Estudiante(String n, String a, int c) {
        this.nombre = n;
        this.apellido = a;
        this.cedula = c;
    }

    // Métodos 
    public void imprimirCedula() {
        System.out.println("La cedula del estudiante es: " + cedula);
    }

    public void imprimir() {
        System.out.println("El nombre: " + nombre + " su apellido: " + apellido + " su cedula: " + cedula);
    }
}
