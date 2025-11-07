package SistemaBancario;

public class CajaDeAhorro extends Cuenta {
    private int impuestoPorTransferir;

    public CajaDeAhorro(String nombre, double saldo) {
        super(nombre, saldo);
        this.impuestoPorTransferir = 100;
    }

    public int getImpuestoPorTransferir() {
        return impuestoPorTransferir;
    }


    @Override
    public void depositar(double monto) {
        if (monto<= getSaldo()){
            setSaldo(getSaldo()-monto-impuestoPorTransferir);
        }
        System.out.println("No se puede");
    }
}
