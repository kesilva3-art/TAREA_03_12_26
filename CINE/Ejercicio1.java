package BIBLIOTECA;

import java.util.Scanner;

public class Ejercicio1 { 
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        mostrarTitulo();

        System.out.print("Nombre: ");
        String nombre = sc.nextLine();
        System.out.print("Entradas: ");
        int entradas = sc.nextInt();
        System.out.print("Precio: ");
        double precio = sc.nextDouble();

        double subtotal = calcularSubtotal(entradas, precio);
        double descuento = calcularDescuento(subtotal, entradas);
        double total = subtotal - descuento;

        mostrarTicket(nombre, subtotal, descuento, total, calcularPuntos(total));
    }

    static void mostrarTitulo() {
        System.out.println("=====");
        System.out.println("TICKET SUPERMAXI");
        System.out.println("===");
    }

    static double calcularSubtotal(int entradas, double precio) {
        return entradas * precio;
    }

    static boolean tieneDescuento(int entradas) {
        return entradas >= 5;
    }

    static double calcularDescuento(double subtotal, int entradas) {
        if (tieneDescuento(entradas)) {
            return subtotal * 0.10;
        }
        return 0;
    }

    static int calcularPuntos(double total) {
        return (int) (total / 5);
    }

    static void mostrarTicket(String nombre, double subtotal, double descuento, double total, int puntos) {
        System.out.println("Cliente: " + nombre);
        System.out.printf("Subtotal: $%.2f\n", subtotal);
        System.out.printf("Descuento: $%.2f\n", descuento);
        System.out.printf("Total: $%.2f\n", total);
        System.out.println("Puntos: " + puntos);
    }
}
    

