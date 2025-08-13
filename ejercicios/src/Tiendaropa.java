import java.util.Scanner;

public class Tiendaropa {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Ingrese el tipo de prenda (camisa, pantalon, chaqueta): ");
        String tipoPrenda = sc.nextLine().toLowerCase();

        System.out.print("Ingrese la cantidad de prendas: ");
        int cantidad = sc.nextInt();

        double precioUnitario;

        switch (tipoPrenda) {
            case "camisa":
                precioUnitario = 25000;
                break;
            case "pantalon":
                precioUnitario = 40000;
                break;
            case "chaqueta":
                precioUnitario = 60000;
                break;
            default:
                System.out.println("Tipo de prenda no válido.");
                sc.close();
                return;
        }

        double total = precioUnitario * cantidad;

        if (cantidad > 5) {
            total -= total * 0.15;
        }

        System.out.println("\n===== FACTURA =====");
        System.out.println("Prenda: " + tipoPrenda);
        System.out.println("Cantidad: " + cantidad);
        System.out.println("Total a pagar: $" + total);

        sc.close();
    }
}