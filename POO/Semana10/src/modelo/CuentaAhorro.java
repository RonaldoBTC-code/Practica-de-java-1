package modelo;

public class CuentaAhorro {
    // Atributos
    private double saldo;

    // Constructor
    public CuentaAhorro() {
        saldo = 0;
    }

    // Métodos
    public double getSaldo() {
        return saldo;
    }

    public boolean depositar(double monto) {
        if (monto <= 0) {
            return false;
        }

        // Compruebo que la suma se pueda guardar antes de cambiar el saldo
        double nuevoSaldo = saldo + monto;
        if (!Double.isFinite(nuevoSaldo)) {
            return false;
        }

        saldo = nuevoSaldo;
        return true;
    }

    public boolean retirar(double monto) {
        if (monto > 0 && monto <= saldo) {
            saldo = saldo - monto;
            return true;
        }

        // Si no alcanza el dinero, el saldo queda igual
        return false;
    }
}
