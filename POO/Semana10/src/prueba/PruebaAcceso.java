package prueba;
import modelo.Acceso;

public class PruebaAcceso {
    public static void main(String[] args) {
        Acceso a = new Acceso();
        System.out.println(a.publico);
        // Sustituir publico por protegido, paquete o privado, de uno en uno.
    }
}
