import java.io.Console;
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
                    iniciarDosJugadores(scanner);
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

    private static void iniciarDosJugadores(Scanner scanner) {
        System.out.print("Nombre del Jugador 1: ");
        String j1 = scanner.nextLine();
        System.out.print("Nombre del Jugador 2: ");
        String j2 = scanner.nextLine();

        ModoDosJugadores competicion = new ModoDosJugadores(j1, j2);

        while (!competicion.haTerminadoCompeticion()) {
            System.out.println("\n--- RONDA " + competicion.getRondaActual() + " de " + ModoDosJugadores.MAX_RONDAS + " ---");
            System.out.println("Marcador: " + competicion.getMarcador());
            System.out.println("Propone palabra: " + competicion.getNombreProponente() + " | Adivina: " + competicion.getNombreAdivinador());

            String palabra = pedirPalabraSecreta(scanner, competicion.getNombreProponente());
            JuegoAhorcado juego = new JuegoAhorcado(palabra);
            boolean adivinadorGano = jugarPartida(scanner, juego, competicion.getNombreAdivinador());
            competicion.registrarResultadoRonda(adivinadorGano);
            System.out.println("Marcador tras la ronda: " + competicion.getMarcador());
        }

        System.out.println("\n========================================");
        System.out.println("FIN DE LA COMPETICION (MEJOR DE 5)");
        System.out.println("Marcador final: " + competicion.getMarcador());
        System.out.println("CAMPEON: " + competicion.getGanadorFinal());
        System.out.println("========================================");
    }

    private static String pedirPalabraSecreta(Scanner scanner, String nombreProponente) {
        Console console = System.console();
        while (true) {
            String palabra;
            if (console != null) {
                char[] oculta = console.readPassword("%s, escribe la palabra secreta (oculta): ", nombreProponente);
                palabra = (oculta == null) ? "" : new String(oculta).trim();
            } else {
                System.out.print(nombreProponente + ", escribe la palabra secreta: ");
                palabra = scanner.nextLine().trim();
                for (int i = 0; i < 40; i++) {
                    System.out.println();
                }
            }

            if (palabra.length() >= 2 && palabra.matches("[a-zA-Z]+")) {
                return palabra.toUpperCase();
            }
            System.out.println("Palabra no valida. Usa solo letras sin espacios (minimo 2 letras).");
        }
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
