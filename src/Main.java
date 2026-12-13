import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        JuegoAhorcado juego = new JuegoAhorcado();

        System.out.println("=== JUEGO DEL AHORCADO (v1.0) ===");

        while (!juego.haTerminado()) {
            System.out.println("\n" + juego.dibujarAhorcado());
            System.out.println("Palabra: " + juego.getProgresoFormateado());
            System.out.println("Errores (" + juego.getIntentosFallidos() + "/" + JuegoAhorcado.MAX_INTENTOS + "): " + juego.getLetrasFalladas());
            System.out.print("Introduce una letra: ");
            String entrada = scanner.nextLine().trim();

            if (entrada.isEmpty() || !Character.isLetter(entrada.charAt(0))) {
                System.out.println("Entrada no valida. Escribe una letra.");
                continue;
            }

            if (juego.intentarLetra(entrada.charAt(0))) {
                System.out.println("Letra acertada.");
            } else {
                System.out.println("Letra incorrecta. Intentos restantes: " + juego.getIntentosRestantes());
            }
        }

        System.out.println("\n" + juego.dibujarAhorcado());
        System.out.println("Palabra: " + juego.getProgresoFormateado());

        if (juego.estaGanado()) {
            System.out.println("VICTORIA. Has adivinado la palabra: " + juego.getPalabraSecreta());
        } else {
            System.out.println("DERROTA. Has agotado los " + JuegoAhorcado.MAX_INTENTOS + " intentos. La palabra era: " + juego.getPalabraSecreta());
        }

        scanner.close();
    }
}