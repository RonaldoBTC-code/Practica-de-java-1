package prueba;

import modelo.CuentaAhorro;
import modelo.Producto;

public class Main {
    public static void main(String[] args) {
        // Creo la cuenta con saldo cero
        CuentaAhorro cuenta = new CuentaAhorro();
        boolean resultado;

        // Depósitos
        resultado = cuenta.depositar(100);
        System.out.println("Depositar 100: " + resultado + " | Saldo " + cuenta.getSaldo());

        resultado = cuenta.depositar(-20);
        System.out.println("Depositar -20: " + resultado + " | Saldo " + cuenta.getSaldo());

        // Retiros
        resultado = cuenta.retirar(30);
        System.out.println("Retirar 30: " + resultado + " | Saldo " + cuenta.getSaldo());

        resultado = cuenta.retirar(500);
        System.out.println("Retirar 500: " + resultado + " | Saldo " + cuenta.getSaldo());

        // Pruebo cada error por separado para que el programa pueda continuar
        Producto sombrero = new Producto("Sombrero", 24.90, 8);
        try {
            sombrero.setPrecio(-1);
        } catch (IllegalArgumentException error) {
            System.out.println(error.getMessage());
        }

        try {
            sombrero.setStock(-1);
        } catch (IllegalArgumentException error) {
            System.out.println(error.getMessage());
        }

        try {
            Producto otro = new Producto(" ", 1, 1);
            System.out.println(otro.getNombre());
        } catch (IllegalArgumentException error) {
            System.out.println(error.getMessage());
        }
    }
}
