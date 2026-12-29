package prueba;

import modelo.Acceso;

public class PruebaAcceso {
    public static void main(String[] args) {
        // Desde el paquete prueba puedo leer el atributo público
        Acceso ejemplo = new Acceso();
        System.out.println(ejemplo.publico);

        // Para comprobar los demás permisos, se prueba una línea a la vez
        // System.out.println(ejemplo.protegido);
        // System.out.println(ejemplo.paquete);
        // System.out.println(ejemplo.privado);
    }
}
