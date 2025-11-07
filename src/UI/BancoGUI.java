package UI;

import Persona.Cliente;
import SistemaBancario.*;
import javax.swing.*;
import java.awt.*;

public class BancoGUI extends JFrame {
    private Banco banco;
    private JComboBox<String> cbClientes;
    private JComboBox<String> cbCuentaOrigen;
    private JComboBox<String> cbCuentaDestino;
    private JTextField txtMonto;
    private JTextArea txtSalida;

    public BancoGUI(Banco banco) {
        super("Simulador Bancario");
        this.banco = banco;

        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(800, 450);
        setLayout(new BorderLayout());

        add(createPanelSeleccion(), BorderLayout.NORTH);
        add(createPanelOperaciones(), BorderLayout.CENTER);
        add(createPanelResultados(), BorderLayout.SOUTH);

        setVisible(true);
    }

    private JPanel createPanelSeleccion() {
        JPanel panel = new JPanel(new GridLayout(3, 2, 5, 5));
        panel.setBorder(BorderFactory.createTitledBorder("Selección de Cliente y Cuentas"));

        panel.add(new JLabel("Seleccionar Cliente:"));
        cbClientes = new JComboBox<>();
        cargarClientes();
        panel.add(cbClientes);

        panel.add(new JLabel("Cuenta Origen:"));
        cbCuentaOrigen = new JComboBox<>();
        cargarCuentasOrigen();
        panel.add(cbCuentaOrigen);

        panel.add(new JLabel("Cuenta Destino:"));
        cbCuentaDestino = new JComboBox<>();
        cargarCuentasDestino();
        panel.add(cbCuentaDestino);

        return panel;


    }

    private JPanel createPanelOperaciones() {
        JPanel panel = new JPanel(new FlowLayout(FlowLayout.LEFT, 10, 10));
        panel.setBorder(BorderFactory.createTitledBorder("Operaciones"));

        panel.add(new JLabel("Monto:"));
        txtMonto = new JTextField(10);
        panel.add(txtMonto);

        JButton btnDepositar = new JButton("Depositar");
        JButton btnRetirar = new JButton("Retirar");
        JButton btnTransferir = new JButton("Transferir entre propias");
        JButton btnConsultar = new JButton("Consultar Saldo");

        panel.add(btnDepositar);
        panel.add(btnRetirar);
        panel.add(btnTransferir);
        panel.add(btnConsultar);

        return panel;
    }

    private JPanel createPanelResultados() {
        JPanel panel = new JPanel(new BorderLayout());
        panel.setBorder(BorderFactory.createTitledBorder("Resultados"));
        txtSalida = new JTextArea(8, 40);
        txtSalida.setEditable(false);
        JScrollPane scroll = new JScrollPane(txtSalida);
        panel.add(scroll, BorderLayout.CENTER);
        return panel;
    }

    public void cargarClientes(){
        for (Cliente cl : banco.getListaClientes()){
            cbClientes.addItem(cl.getNombre()+ ", "+ cl.getCuentas());
        }
    }

    public void cargarCuentasOrigen(){
        for (Cuenta c : banco.listaCuentas() ){
            cbCuentaOrigen.addItem(c.getNombre() + "," + c.getSaldo());
        }
    }

    public void cargarCuentasDestino(){
        for (Cuenta c : banco.listaCuentas() ){
            cbCuentaDestino.addItem(c.getNombre() + "," + c.getSaldo());
        }
    }


}
