package prueba;
import modelo.CuentaAhorro;
import modelo.Producto;

public class Main {
    public static void main(String[] args) {
        CuentaAhorro c = new CuentaAhorro();
        System.out.println("Depositar 100: " + c.depositar(100) + " | Saldo " + c.getSaldo());
        System.out.println("Depositar -20: " + c.depositar(-20) + " | Saldo " + c.getSaldo());
        System.out.println("Retirar 30: " + c.retirar(30) + " | Saldo " + c.getSaldo());
        System.out.println("Retirar 500: " + c.retirar(500) + " | Saldo " + c.getSaldo());
        Producto p = new Producto("Sombrero", 24.90, 8);
        try { p.setPrecio(-1); } catch (IllegalArgumentException e) { System.out.println(e.getMessage()); }
        try { p.setStock(-1); } catch (IllegalArgumentException e) { System.out.println(e.getMessage()); }
        try { new Producto(" ", 1, 1); } catch (IllegalArgumentException e) { System.out.println(e.getMessage()); }
    }
}
