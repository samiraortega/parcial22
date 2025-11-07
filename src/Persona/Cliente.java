package Persona;

import SistemaBancario.Cuenta;

import java.util.ArrayList;
import java.util.List;

public class Cliente {

    private String nombre;
    private ArrayList<Cuenta>cuentas;

    public Cliente(String nombre) {
        this.nombre = nombre;
        this.cuentas= new ArrayList<>();
    }

    public String getNombre() {
        return nombre;
    }



    public ArrayList<Cuenta> getCuentas() {
        return cuentas;
    }

    public void agregarCuentas (Cuenta cuenta){
        cuentas.add(cuenta);
    }

    public String mostrarInfo(){
        return getNombre();
    }
}
