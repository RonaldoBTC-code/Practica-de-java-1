public class Estudiante extends Persona {

    // Atributos
    private String matricula;

    // Constructor
    public Estudiante(String nombre, int edad, String matricula) {
        // Persona se encarga del nombre y la edad.
        super(nombre, edad);
        this.matricula = matricula;
    }

    // Métodos
    @Override
    public void mostrarInformacion() {
        super.mostrarInformacion();
        System.out.println(" | Estudiante | " + matricula);
    }
}
