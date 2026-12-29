public class Persona {
    private String nombre;
    private int edad;

    public Persona(String nombre, int edad) {
        if (edad <= 0) throw new IllegalArgumentException("Edad inválida");
        this.nombre = nombre;
        this.edad = edad;
    }

    public String getNombre() { return nombre; }
    public int getEdad() { return edad; }
    public void mostrarInformacion() {
        System.out.print(nombre + ", " + edad + " años");
    }
}
