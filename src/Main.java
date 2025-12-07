import depurador.DepuradorRecursivo;
import funciones.*;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        DepuradorRecursivo depurador = new DepuradorRecursivo();

        while (true) {
            mostrarMenu();
            int opcion = scanner.nextInt();

            if (opcion == 0) {
                System.out.println("\n¡Hasta luego! ");
                break;
            }

            FuncionRecursiva funcion = seleccionarFuncion(opcion);
            if (funcion == null) {
                System.out.println(" Opción inválida\n");
                continue;
            }

            System.out.print("\nIngresa el valor de n: ");
            int n = scanner.nextInt();

            if (n < 0) {
                System.out.println(" El valor debe ser >= 0\n");
                continue;
            }

            System.out.println();
            depurador.ejecutarYMostrar(funcion, n);

            System.out.println("Presiona ENTER para continuar...");
            scanner.nextLine(); // Consumir newline
            scanner.nextLine(); // Esperar ENTER
        }

        scanner.close();
    }

    private static void mostrarMenu() {
        System.out.println("╔══════════════════════════════════════════════╗");
        System.out.println("║  DEPURADOR DE RECURSIÓN - ITSON              ║");
        System.out.println("║  Estructura de Datos                         ║");
        System.out.println("╚══════════════════════════════════════════════╝");
        System.out.println();
        System.out.println("Selecciona una función recursiva:");
        System.out.println("  1. Fibonacci");
        System.out.println("  2. Factorial");
        System.out.println("  3. Suma 1 hasta N");
        System.out.println("  0. Salir");
        System.out.println();
        System.out.print("Opción: ");
    }

    private static FuncionRecursiva seleccionarFuncion(int opcion) {
        return switch (opcion) {
            case 1 -> new Fibonacci();
            case 2 -> new Factorial();
            case 3 -> new SumaN();
            default -> null;
        };
    }
}