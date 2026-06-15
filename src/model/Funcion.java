package model;

public class Funcion {


    private final Pelicula pelicula;
    private final String horario;
    private final int capacidadSala;

    private int asientosDisponibles;
    private int entradasVendidas;


    //constructor
    public Funcion(Pelicula pelicula, String horario, int capacidadSala) {
        this.pelicula = pelicula;
        this.horario = horario;
        this.capacidadSala = capacidadSala;
        this.asientosDisponibles = capacidadSala;
        this.entradasVendidas = 0;
    }


    //GET
    public Pelicula getPelicula() {
        return pelicula;
    }

    public String getHorario() {
        return horario;
    }

    public int getCapacidadSala() {
        return capacidadSala;
    }

    public int getAsientosDisponibles() {
        return asientosDisponibles;
    }

    public int getEntradasVendidas() {
        return entradasVendidas;
    }

        public boolean venderEntrada() {
        if (asientosDisponibles > 0) {
            asientosDisponibles--;
            entradasVendidas++;
            return true;
        }else {
            System.out.println("No hay asientos disponibles para esta función ");
        }
        return false;
    }

    public void mostrarInformacion() {
        System.out.println("Película: " + pelicula.getTitulo());
        System.out.println("Horario: " + horario);
        System.out.println("Capacidad: " + capacidadSala);
        System.out.println("Asientos disponibles: " + asientosDisponibles);
        System.out.println("Entradas vendidas: " + entradasVendidas);
    }
}