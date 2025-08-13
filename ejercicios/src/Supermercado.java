import java.util.Scanner;

public class Supermercado {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Ingrese el total de la compra: ");
        double totalCompra = sc.nextDouble();

        System.out.print("Ingrese la cantidad de productos comprados: ");
        int cantidadProductos = sc.nextInt();


        System.out.print("¿El cliente tiene membresía? (si/no): ");
        String tieneMembresia = sc.next().toLowerCase();

        double descuento = 0.0;

        if (tieneMembresia.equals("si")) {
            descuento += 0.10;
        }

        if (cantidadProductos > 10) {
            descuento += 0.05;
        }

        double totalFinal = totalCompra - (totalCompra * descuento);

        System.out.println("\n===== FACTURA =====");
        System.out.println("Total compra antes de descuento: $" + totalCompra);
        System.out.println("Descuento aplicado: " + (descuento * 100) + "%");
        System.out.println("Total final a pagar: $" + totalFinal);

        sc.close();
    }
}