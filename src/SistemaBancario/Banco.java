package SistemaBancario;


import Persona.Cliente;

import java.util.ArrayList;

public class Banco {

    private ArrayList<Cliente>listaClientes;
    private Cliente cliente;

    public Banco() {
        this.listaClientes = new ArrayList<>();
        this.cliente=cliente;
    }

    public void agregarCliente (Cliente cliente){
        listaClientes.add(cliente);
    }

    public ArrayList<Cliente> getListaClientes() {
        return listaClientes;
    }

    public ArrayList<Cuenta> listaCuentas(){
        return cliente.getCuentas();
    }
}
