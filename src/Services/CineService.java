package Services;

import model.Cliente;
import model.Entrada;
import model.Funcion;
import model.Pelicula;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class CineService {

    private final List<Cliente> clientes = new ArrayList<>();//guarda clientes
    Scanner sc = new Scanner(System.in);

    private final List<Pelicula> peliculas = new ArrayList<>();//guarda peliculas
    private final List<Funcion> funciones = new ArrayList<>();//guarda las funciones
    private final List<Entrada> entradas = new ArrayList<>();


    public void crearCliente() {
        System.out.print("Nombre: ");
        String nombre = sc.nextLine();

        System.out.print("Rut: ");
        String rut = sc.nextLine();

        System.out.print("Número: ");
        int numero = Integer.parseInt(sc.nextLine());
        // Verificar si ya existe
        for (Cliente cliente : clientes) {
            if (cliente.getRut().equals(rut)) {
                System.out.println("Cliente ya existe a existe .");
                return;
            }
        }

        Cliente cliente = new Cliente(nombre, numero, rut);

        clientes.add(cliente);

        System.out.println("Cliente registrado correctamente.");
    }

    public CineService() {
        cargarPeliculas();
    }
    private void cargarPeliculas() {
        Pelicula p1 = new Pelicula("El eterno resplandor de una mente sin recuerdos", 55);
        peliculas.add(p1);

        Pelicula p2 = new Pelicula("Tierra de osos", 59);
        peliculas.add(p2);

        Pelicula p3 = new Pelicula("Minions", 60);
        peliculas.add(p3);

        Pelicula p4 = new Pelicula("La sirenita", 69);
        peliculas.add(p4);

        //FUNCIONES
        funciones.add(new Funcion(p1, "12:00", 60));
        funciones.add(new Funcion(p2, "14:00", 60));
        funciones.add(new Funcion(p3, "16:00", 60));
        funciones.add(new Funcion(p4, "18:00", 60));
    }

    public void verCartelera(){
        for (Pelicula pelicula : peliculas) {
            System.out.println(pelicula);
        }
    }

    public void comprarEntradas() {


        System.out.println("--- PROCESO DE COMPRA DE ENTRADAS ---");

        System.out.print("Ingrese el RUT del cliente ");
        String rutCliente = sc.nextLine();

        // Buscar si el cliente ya existe en la lista
        Cliente clienteAsociado = null;
        for (Cliente c : clientes) {
            if (c.getRut().equals(rutCliente)) {
                clienteAsociado = c;
                break;
            }
        }

        if (clienteAsociado == null) {
            System.out.println("Error: El cliente no está registrado en el sistema.");
            return;
        }
        System.out.println("Cliente encontrado: " + clienteAsociado.getNombre());


        if (funciones.isEmpty()) {
            System.out.println("Lo sentimos, no hay funciones disponibles en este momento.");
            return;
        }

        // FUNCIONES
        System.out.println("\n--- FUNCIONES DISPONIBLES ---");
        for (int i = 0; i < funciones.size(); i++) {
            Funcion f = funciones.get(i);
            System.out.println((i + 1) + ") " + f.getPelicula().getTitulo() + " - Horario: " + f.getHorario() + " [Asientos: " + f.getAsientosDisponibles() + "]");
        }

        // OPCION
        System.out.print("Seleccione el número de la función: ");
        int opcionFuncion = sc.nextInt();
        sc.nextLine();
        // Validamos que el número ingresado esté dentro del rango de la list
        if (opcionFuncion < 1 || opcionFuncion > funciones.size()) {
            System.out.println("Opción inválida. Compra cancelada.");
            return;
        }

        Funcion funcionSeleccionada = funciones.get(opcionFuncion - 1);

        // ASIENTOS
        if (funcionSeleccionada.venderEntrada()) {
            Entrada nuevaEntrada = new Entrada(clienteAsociado, funcionSeleccionada);
            entradas.add(nuevaEntrada);

            System.out.println("\n¡Compra realizada con éxito!");
            nuevaEntrada.mostrarInformacion();
        } else {
            System.out.println("No se pudo procesar la compra.");
        }
    }


    public void verEntradas(){


        System.out.println("--- ENTRADAS COMPRADAS POR CLIENTE ---");
        System.out.print("Ingrese el RUT del cliente: ");
        String rutCliente = sc.nextLine();

        //VER SI CLIENTE EXISTE
        Cliente clienteEncontrado = null;
        for (Cliente c : clientes) {
            if (c.getRut().equals(rutCliente)) {
                clienteEncontrado = c;
                break;
            }
        }

        if (clienteEncontrado == null) {
            System.out.println("Error: El cliente con RUT " + rutCliente + " no está registrado.");
            return; //
        }

        System.out.println("\nHistorial de entradas para: " + clienteEncontrado.getNombre());
        System.out.println("----------------------------------------");

        // ENTRADAS
        int contadorEntradas = 0;
        for (Entrada entrada : entradas) {
            // Comparam RUT del cliente de la entrada con el RUT buscado
            if (entrada.getCliente().getRut().equals(rutCliente)) {
                contadorEntradas++;
                System.out.println("Entrada N°" + contadorEntradas);


                entrada.mostrarInformacion();
                System.out.println("================");
            }
        }
        if (contadorEntradas == 0) {
            System.out.println("Este cliente aún no ha comprado ninguna entrada.");
        }
    }

}







