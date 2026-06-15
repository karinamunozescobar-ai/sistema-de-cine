package app;

import Services.CineService;

import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        CineService cine = new CineService();
        Scanner sc = new Scanner(System.in);

        boolean salir = false;

        while (!salir) {

            System.out.println("=== Cine ===");
            System.out.println("1) Crear cliente");
            System.out.println("2) Ver cartelera");
            System.out.println("3) Comprar entrada");
            System.out.println("4) Ver entradas del cliente");
            System.out.println("0) Salir");

            System.out.print("Ingresa una opción: ");
            int opcion = sc.nextInt();

            switch (opcion) {
                case 1 -> cine.crearCliente();
                case 2 -> cine.verCartelera();
                case 3 -> cine.comprarEntradas();
                case 4 -> cine.verEntradas();
                case 0 -> salir = true;
            }
        }
    }
}