package biblioteca;

public class Metodos {

    private static final double PORCENTAJE_DESCUENTO = 0.10;
    private static final int MINIMO_ENTRADAS_DESCUENTO = 5;
    private static final double MONTO_POR_PUNTO = 5.0;

    public static void mostrarTitulo() {
        System.out.println("==========================================");
        System.out.println("           CINE ESPE - TICKET             ");
        System.out.println("==========================================");
    }

    public static double calcularSubtotal(int entradas, double precio) {
        if (entradas <= 0 || precio < 0) {
            throw new IllegalArgumentException("Las entradas deben ser mayores a 0 y el precio no puede ser negativo.");
        }
        return entradas * precio;
    }

    public static boolean tieneDescuento(int entradas) {
        return entradas >= MINIMO_ENTRADAS_DESCUENTO;
    }

    public static double calcularDescuento(double subtotal, int entradas) {
        if (subtotal < 0) {
            throw new IllegalArgumentException("El subtotal no puede ser negativo.");
        }
        if (tieneDescuento(entradas)) {
            return subtotal * PORCENTAJE_DESCUENTO;
        }
        return 0.0;
    }

    public static double calcularTotal(double subtotal, double descuento) {
        double total = subtotal - descuento;
        return Math.max(total, 0.0);
    }

    public static int calcularPuntos(double total) {
        if (total <= 0) {
            return 0;
        }
        return (int) (total / MONTO_POR_PUNTO);
    }

    public static void mostrarTicket(String nombre, double subtotal, double descuento, double total, int puntos) {
        String cliente = (nombre == null || nombre.isBlank()) ? "Consumidor Final" : nombre.trim();

        mostrarTitulo();
        System.out.println("Cliente:   " + cliente);
        System.out.printf("Subtotal:  $%.2f%n", subtotal);
        System.out.printf("Descuento: $%.2f%n", descuento);
        System.out.printf("Total:     $%.2f%n", total);
        System.out.println("Puntos:    " + puntos);
        System.out.println("==========================================");
    }

    public static void main(String[] args) {
        String nombreCliente = "Ana Torres";
        int entradas = 5;
        double precioEntrada = 6.50;

        double subtotal = calcularSubtotal(entradas, precioEntrada);
        double descuento = calcularDescuento(subtotal, entradas);
        double total = calcularTotal(subtotal, descuento);
        int puntos = calcularPuntos(total);

        mostrarTicket(nombreCliente, subtotal, descuento, total, puntos);
    }
}