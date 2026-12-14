import java.util.Scanner;

public class Descuentocompra {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("Nombre del cliente: ");
        String nombreCliente = scanner.nextLine();

        System.out.println("Ingrese valor de compra: ");
        double valorOriginal = scanner.nextDouble();

        double porcentajeDescuento = 0.0;

        if (valorOriginal >= 500000) {
            porcentajeDescuento = 0.15;
        } else if (valorOriginal >= 250000) {
            porcentajeDescuento = 0.10;
        } else if (valorOriginal >= 100000) {
            porcentajeDescuento = 0.05;
        } else {
            porcentajeDescuento = 0.0;
        }

        double valorDescuento = valorOriginal * porcentajeDescuento;
        double totalFinal = valorOriginal - valorDescuento;

        System.out.println("Resumen Compra");
        System.out.println("Cliente: " + nombreCliente);
        System.out.println("Valor original: " + valorOriginal);
        System.out.println("Porcentaje de descuento: " + (int)(porcentajeDescuento * 100) + "%");
        System.out.println("Valor del descuento: " + valorDescuento);
        System.out.println("Total a pagar: " + totalFinal);
    }
}
