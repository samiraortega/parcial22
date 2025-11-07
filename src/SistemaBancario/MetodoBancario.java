package SistemaBancario;

public interface MetodoBancario {
    void depositar(double monto);
    boolean retirar(double monto);
    boolean transferir(Cuenta destino, double monto);
    double consultarSaldo();
}
