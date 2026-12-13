import java.util.Random;

public class JuegoAhorcado {
    private static final String[] PALABRAS = {
        "JAVA", "SOFTWARE", "MEDICION", "GITHUB",
        "PROYECTO", "CALIDAD", "AHORCADO", "PROCESO"
    };

    private final String palabraSecreta;
    private final char[] progreso;

    public JuegoAhorcado() {
        Random random = new Random();
        this.palabraSecreta = PALABRAS[random.nextInt(PALABRAS.length)];
        this.progreso = new char[this.palabraSecreta.length()];
        for (int i = 0; i < this.progreso.length; i++) {
            this.progreso[i] = '_';
        }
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

    public String getPalabraSecreta() {
        return palabraSecreta;
    }
}