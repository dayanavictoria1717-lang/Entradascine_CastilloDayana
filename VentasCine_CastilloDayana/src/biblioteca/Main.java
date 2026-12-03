package biblioteca;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Nombre del cliente: ");
        String nombre = sc.nextLine();

        System.out.print("Cantidad de entradas: ");
        int entradas = sc.nextInt();

        System.out.print("Precio por cada entrada: ");
        double precio = sc.nextDouble();

        double subtotal = Metodos.calcularSubtotal(entradas, precio);
        double descuento = Metodos.calcularDescuento(subtotal, entradas);
        double total = subtotal - descuento;
        int puntos = Metodos.calcularPuntos(total);

        System.out.println();
        Metodos.mostrarTitulo();
        Metodos.mostrarTicket(nombre, subtotal, descuento, total, puntos);
    }
}