import Persona.Cliente;
import SistemaBancario.*;
import UI.BancoGUI;

import javax.swing.*;

public class Main {
    public static void main(String[] args) {
        Banco banco = new Banco();

        Cliente cliente1 = new Cliente("Samira");
        cliente1.agregarCuentas(new CajaDeAhorro("Cuenta ahorro 1",2000));
        cliente1.agregarCuentas(new CuentaCorriente("Cuenta Corriente 1",2000));
        banco.agregarCliente(cliente1);

        Cliente cliente2 = new Cliente("Kelly");
        cliente2.agregarCuentas(new CajaDeAhorro("Cuenta ahorro 1",4000));
        cliente2.agregarCuentas(new CuentaCorriente("Cuenta corriente 1",4000));
        banco.agregarCliente(cliente2);
        SwingUtilities.invokeLater(() -> new BancoGUI(banco));

    }
}