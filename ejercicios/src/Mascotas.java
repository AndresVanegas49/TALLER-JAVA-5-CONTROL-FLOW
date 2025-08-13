import java.util.Scanner;

public class    Mascotas {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Ingrese el tipo de animal (perro, gato, ave, otro): ");
        String tipoAnimal = sc.nextLine().toLowerCase();

        System.out.print("Ingrese la edad del animal en años: ");
        int edad = sc.nextInt();

        String veterinario = "";
        boolean vacunacionAdicional = false;

        switch (tipoAnimal) {
            case "perro":
                veterinario = "Dr. López (Especialista en perros)";
                if (edad > 5) {
                    vacunacionAdicional = true;
                }
                break;
            case "gato":
                veterinario = "Dra. Martínez (Especialista en gatos)";
                if (edad > 5) {
                    vacunacionAdicional = true;
                }
                break;
            case "ave":
                veterinario = "Dr. Pérez (Especialista en aves)";
                break;
            default:
                veterinario = "Dra. Ramírez (Veterinaria general)";
                break;
        }
        System.out.println("\n===== INFORME DE CONSULTA =====");
        System.out.println("Tipo de animal: " + tipoAnimal);
        System.out.println("Edad: " + edad + " años");
        System.out.println("Veterinario asignado: " + veterinario);
        if (vacunacionAdicional) {
            System.out.println("Recomendación: Vacunación adicional necesaria.");
        } else {
            System.out.println("Recomendación: No requiere vacunación adicional.");
        }

        sc.close();
    }
}
