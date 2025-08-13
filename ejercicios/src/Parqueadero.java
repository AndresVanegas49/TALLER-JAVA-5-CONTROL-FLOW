import java.util.Scanner;

public class Parqueadero {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Ingrese el tipo de vehículo (auto, moto, bicicleta): ");
        String tipoVehiculo = sc.nextLine().toLowerCase();

        System.out.print("Ingrese la hora de llegada (0-23): ");
        int horaLlegada = sc.nextInt();

        double costoBase;

        switch (tipoVehiculo) {
            case "auto":
                costoBase = 5000;
                break;
            case "moto":
                costoBase = 3000;
                break;
            case "bicicleta":
                costoBase = 1000;
                break;
            default:
                System.out.println("Tipo de vehículo no válido.");
                sc.close();
                return;
        }

        double costoTotal = costoBase;
        if (horaLlegada >= 20) {
            costoTotal += costoBase * 0.20;
        }

        System.out.println("\n===== FACTURA PARQUEADERO =====");
        System.out.println("Vehículo: " + tipoVehiculo);
        System.out.println("Hora de llegada: " + horaLlegada + ":00");
        System.out.println("Costo total: $" + costoTotal);

        sc.close();
    }
}
