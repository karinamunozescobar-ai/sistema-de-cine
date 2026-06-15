package model;

public class Entrada {

    private final Cliente cliente;
    private final Funcion funcion;

    public Entrada(Cliente cliente, Funcion funcion) {
        this.cliente = cliente;
        this.funcion = funcion;
    }

    public Cliente getCliente() {
        return cliente;
    }

    public Funcion getFuncion() {
        return funcion;
    }

    public void mostrarInformacion() {
        System.out.println("Cliente: " + cliente.getNombre());
        System.out.println("Película: " + funcion.getPelicula().getTitulo());
        System.out.println("Horario: " + funcion.getHorario());
    }
}