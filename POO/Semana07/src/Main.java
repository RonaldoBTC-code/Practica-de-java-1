import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        // Guardo estudiantes y docentes en la misma lista
        List<Persona> personas = new ArrayList<>();
        Scanner teclado = new Scanner(System.in);
        String opcion;

        // Menú principal
        do {
            System.out.print("1. Registrar estudiante   2. Registrar docente   ");
            System.out.println("3. Mostrar todos   0. Salir");
            opcion = teclado.nextLine();

            if (opcion.equals("1") || opcion.equals("2")) {
                registrar(personas, teclado, opcion);
            } else if (opcion.equals("3")) {
                for (Persona persona : personas) {
                    persona.mostrarInformacion();
                }
                System.out.println("Total: " + personas.size());
            } else if (!opcion.equals("0")) {
                System.out.println("Opción incorrecta");
            }
        } while (!opcion.equals("0"));

        teclado.close();
    }

    // Métodos
    public static void registrar(List<Persona> personas, Scanner teclado, String opcion) {
        // Datos que tienen en común
        System.out.println("Nombre:");
        String nombre = teclado.nextLine();
        System.out.println("Edad:");

        // Si la edad no es válida, regreso al menú sin guardar la persona
        int edad;
        try {
            String dato = teclado.nextLine();
            edad = Integer.parseInt(dato.trim());
        } catch (NumberFormatException error) {
            System.out.println("Escriba un entero.");
            return;
        }

        if (edad <= 0) {
            System.out.println("La edad debe ser positiva.");
            return;
        }

        // Pido el dato que corresponde a cada tipo de persona
        if (opcion.equals("1")) {
            System.out.println("Matrícula:");
            String matricula = teclado.nextLine();
            Estudiante estudiante = new Estudiante(nombre, edad, matricula);
            personas.add(estudiante);
        } else {
            System.out.println("Área:");
            String area = teclado.nextLine();
            Docente docente = new Docente(nombre, edad, area);
            personas.add(docente);
        }
    }
}
