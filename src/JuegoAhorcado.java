import java.util.Random;

public class JuegoAhorcado {
    public static final int MAX_INTENTOS = 6;

    private static final String[] PALABRAS = {
        "JAVA", "SOFTWARE", "MEDICION", "GITHUB",
        "PROYECTO", "CALIDAD", "AHORCADO", "PROCESO"
    };

    private static final String[] DIBUJOS = {
        "  +---+\n  |   |\n      |\n      |\n      |\n      |\n=========",
        "  +---+\n  |   |\n  O   |\n      |\n      |\n      |\n=========",
        "  +---+\n  |   |\n  O   |\n  |   |\n      |\n      |\n=========",
        "  +---+\n  |   |\n  O   |\n /|   |\n      |\n      |\n=========",
        "  +---+\n  |   |\n  O   |\n /|\\  |\n      |\n      |\n=========",
        "  +---+\n  |   |\n  O   |\n /|\\  |\n /    |\n      |\n=========",
        "  +---+\n  |   |\n  O   |\n /|\\  |\n / \\  |\n      |\n========="
    };

    private final String palabraSecreta;
    private final char[] progreso;
    private int intentosFallidos;
    private final StringBuilder letrasFalladas;
    private final StringBuilder letrasProbadas;

    public JuegoAhorcado() {
        this(seleccionarPalabraAleatoria());
    }

    public JuegoAhorcado(String palabraPersonalizada) {
        this.palabraSecreta = palabraPersonalizada.trim().toUpperCase();
        this.progreso = new char[this.palabraSecreta.length()];
        for (int i = 0; i < this.progreso.length; i++) {
            this.progreso[i] = '_';
        }
        this.intentosFallidos = 0;
        this.letrasFalladas = new StringBuilder();
        this.letrasProbadas = new StringBuilder();
    }

    private static String seleccionarPalabraAleatoria() {
        Random random = new Random();
        return PALABRAS[random.nextInt(PALABRAS.length)];
    }

    public boolean yaFueProbada(char letra) {
        char letraMayus = Character.toUpperCase(letra);
        return letrasProbadas.indexOf(String.valueOf(letraMayus)) != -1;
    }

    public boolean intentarLetra(char letra) {
        char letraMayus = Character.toUpperCase(letra);
        if (!yaFueProbada(letraMayus)) {
            letrasProbadas.append(letraMayus);
        }

        boolean acierto = false;
        for (int i = 0; i < palabraSecreta.length(); i++) {
            if (palabraSecreta.charAt(i) == letraMayus) {
                progreso[i] = letraMayus;
                acierto = true;
            }
        }
        if (!acierto) {
            intentosFallidos++;
            if (letrasFalladas.length() > 0) {
                letrasFalladas.append(' ');
            }
            letrasFalladas.append(letraMayus);
        }
        return acierto;
    }

    public String getProgresoFormateado() {
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < progreso.length; i++) {
            sb.append(progreso[i]);
            if (i < progreso.length - 1) {
                sb.append(' ');
            }
        }
        return sb.toString();
    }

    public String dibujarAhorcado() {
        int indice = Math.min(intentosFallidos, MAX_INTENTOS);
        return DIBUJOS[indice];
    }

    public int getIntentosFallidos() {
        return intentosFallidos;
    }

    public int getIntentosRestantes() {
        return MAX_INTENTOS - intentosFallidos;
    }

    public String getLetrasFalladas() {
        return letrasFalladas.length() == 0 ? "Ninguna" : letrasFalladas.toString();
    }

    public String getPalabraSecreta() {
        return palabraSecreta;
    }

    public boolean estaGanado() {
        for (char c : progreso) {
            if (c == '_') {
                return false;
            }
        }
        return true;
    }

    public boolean estaPerdido() {
        return intentosFallidos >= MAX_INTENTOS;
    }

    public boolean haTerminado() {
        return estaGanado() || estaPerdido();
    }
}
