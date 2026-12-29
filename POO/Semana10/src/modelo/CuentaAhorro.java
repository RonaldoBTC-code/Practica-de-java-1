package modelo;

public class CuentaAhorro {
    private double saldo;
    public double getSaldo() { return saldo; }

    public boolean depositar(double monto) {
        if (!(monto > 0) || !Double.isFinite(saldo + monto)) return false;
        saldo += monto;
        return true;
    }

    public boolean retirar(double monto) {
        if (!(monto > 0) || monto > saldo) return false;
        saldo -= monto;
        return true;
    }
}
