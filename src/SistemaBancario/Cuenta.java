package SistemaBancario;

import Persona.Cliente;

import java.util.ArrayList;

public abstract class Cuenta implements MetodoBancario  {

    private double saldo;
    private String nombre;

    public Cuenta( String nombre, double saldo) {
        this.saldo = 0;
    }

    public double getSaldo() {
        return saldo;
    }

    public void setSaldo(double saldo) {
        this.saldo = saldo;
    }

    public String getNombre() {
        return nombre;
    }

    @Override
    public void depositar(double monto) {
        if (monto <= getSaldo()){
            setSaldo(getSaldo()+monto);
        }
    }

    @Override
    public boolean retirar(double monto) {
        if (monto <= getSaldo()){
            setSaldo(getSaldo()-monto);
        }
        return false;
    }

    @Override
    public boolean transferir(Cuenta destino, double monto) {
        if (monto<= getSaldo()){
            destino.setSaldo(+monto);
        }
        return false;
    }

    @Override
    public double consultarSaldo() {
        return  getSaldo();
    }
}
