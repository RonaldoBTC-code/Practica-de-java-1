import java.util.*;

public class Main {
    public static void main(String[] args) {
        List<Persona> personas = new ArrayList<>();
        Scanner teclado = new Scanner(System.in);
        while (true) {
            System.out.println("1. Registrar estudiante   2. Registrar docente   3. Mostrar todos   0. Salir");
            String opcion = teclado.nextLine();
            if (opcion.equals("0")) break;
            if (opcion.equals("3")) {
                for (Persona p : personas) p.mostrarInformacion();
                System.out.println("Total: " + personas.size());
                continue;
            }
            if (!opcion.equals("1") && !opcion.equals("2")) {
                System.out.println("Opción incorrecta");
                continue;
            }
            System.out.println("Nombre:");
            String nombre = teclado.nextLine();
            System.out.println("Edad:");
            int edad;
            try {
                edad = Integer.parseInt(teclado.nextLine().trim());
            } catch (NumberFormatException e) {
                System.out.println("Escriba un entero.");
                continue;
            }
            if (edad <= 0) {
                System.out.println("La edad debe ser positiva.");
                continue;
            }
            if (opcion.equals("1")) {
                System.out.println("Matrícula:");
                personas.add(new Estudiante(nombre, edad, teclado.nextLine()));
            } else {
                System.out.println("Área:");
                personas.add(new Docente(nombre, edad, teclado.nextLine()));
            }
        }
    }
}
