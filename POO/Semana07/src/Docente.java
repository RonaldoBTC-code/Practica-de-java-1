public class Docente extends Persona {

    // Atributos
    private String area;

    // Constructor
    public Docente(String nombre, int edad, String area) {
        // Persona se encarga del nombre y la edad.
        super(nombre, edad);
        this.area = area;
    }

    // Métodos
    @Override
    public void mostrarInformacion() {
        super.mostrarInformacion();
        System.out.println(" | Docente | " + area);
    }
}
