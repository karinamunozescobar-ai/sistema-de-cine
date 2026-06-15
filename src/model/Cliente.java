package model;

import java.util.ArrayList;
import java.util.List;

public class Cliente extends Persona{

    private List<Entrada> entradas = new ArrayList<>();

    private final String rut;
    private final int numero;


    public Cliente(String nombre, int numero, String rut) {
        super(nombre);
        this.numero = numero;
        this.rut = rut;
    }

    public int getNumero() {
        return numero;
    }

    public String getRut() {
        return rut;
    }

    public void agregarEntrada(Entrada E) {
        entradas.add(E);
    }

    public List<Entrada> getEntradas() {
        return entradas;
    }
}