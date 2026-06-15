package model;

public class Pelicula {

    private final String titulo;
    private int duracion;

    public Pelicula(String titulo, int duracion) {
        this.titulo = titulo;
        this.duracion = duracion;
    }

    public String getTitulo() {
        return titulo;
    }

    public int getDuracion() {
        return duracion;
    }

    public void mostrarInformacion() {
        System.out.println("Título: " + titulo + " Duración: " + duracion);
    }

    @Override
    public String toString() {
        return "Película: " + this.titulo + " | Duración: " + this.duracion + " min";
    }
}