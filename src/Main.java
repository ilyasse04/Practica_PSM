import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        JuegoAhorcado juego = new JuegoAhorcado();

        System.out.println("=== JUEGO DEL AHORCADO (v1.0) ===");

        for (int turno = 0; turno < 5; turno++) {
            System.out.println("\nPalabra: " + juego.getProgresoFormateado());
            System.out.print("Introduce una letra: ");
            String entrada = scanner.nextLine().trim();

            if (entrada.isEmpty() || !Character.isLetter(entrada.charAt(0))) {
                System.out.println("Entrada no valida. Escribe una letra.");
                continue;
            }

            if (juego.intentarLetra(entrada.charAt(0))) {
                System.out.println("Acierto.");
            } else {
                System.out.println("Fallo.");
            }
        }

        System.out.println("Progreso final de prueba: " + juego.getProgresoFormateado());
        scanner.close();
    }
}