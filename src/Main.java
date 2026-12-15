import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        boolean salir = false;

        while (!salir) {
            System.out.println("\n=== JUEGO DEL AHORCADO (v1.1) ===");
            System.out.println("1. Un jugador (contra el sistema)");
            System.out.println("2. Dos jugadores (al mejor de 5 partidas)");
            System.out.println("3. Salir");
            System.out.print("Elige una opcion: ");
            String opcion = scanner.nextLine().trim();

            switch (opcion) {
                case "1":
                    JuegoAhorcado juego = new JuegoAhorcado();
                    jugarPartida(scanner, juego, "Jugador");
                    break;
                case "2":
                    System.out.println("Modo dos jugadores en construccion...");
                    break;
                case "3":
                    salir = true;
                    System.out.println("Hasta pronto.");
                    break;
                default:
                    System.out.println("Opcion no valida. Elige 1, 2 o 3.");
            }
        }

        scanner.close();
    }

    public static boolean jugarPartida(Scanner scanner, JuegoAhorcado juego, String nombreAdivinador) {
        while (!juego.haTerminado()) {
            System.out.println("\n" + juego.dibujarAhorcado());
            System.out.println("Turno de " + nombreAdivinador);
            System.out.println("Palabra: " + juego.getProgresoFormateado());
            System.out.println("Errores (" + juego.getIntentosFallidos() + "/" + JuegoAhorcado.MAX_INTENTOS + "): " + juego.getLetrasFalladas());
            System.out.print("Introduce una letra: ");
            String entrada = scanner.nextLine().trim();

            if (entrada.isEmpty() || !Character.isLetter(entrada.charAt(0))) {
                System.out.println("Entrada no valida. Escribe una letra.");
                continue;
            }

            char letra = entrada.charAt(0);
            if (juego.yaFueProbada(letra)) {
                System.out.println("Ya habias probado la letra '" + Character.toUpperCase(letra) + "'. Intenta con otra.");
                continue;
            }

            if (juego.intentarLetra(letra)) {
                System.out.println("Letra acertada.");
            } else {
                System.out.println("Letra incorrecta. Intentos restantes: " + juego.getIntentosRestantes());
            }
        }

        System.out.println("\n" + juego.dibujarAhorcado());
        System.out.println("Palabra: " + juego.getProgresoFormateado());

        if (juego.estaGanado()) {
            System.out.println("VICTORIA de " + nombreAdivinador + ". Palabra: " + juego.getPalabraSecreta());
            return true;
        } else {
            System.out.println("DERROTA de " + nombreAdivinador + ". La palabra era: " + juego.getPalabraSecreta());
            return false;
        }
    }
}
