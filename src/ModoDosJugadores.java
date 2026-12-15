public class ModoDosJugadores {
    public static final int MAX_RONDAS = 5;
    public static final int VICTORIAS_PARA_GANAR = 3;

    private final String nombreJugador1;
    private final String nombreJugador2;
    private int puntosJugador1;
    private int puntosJugador2;
    private int rondaActual;

    public ModoDosJugadores(String nombreJugador1, String nombreJugador2) {
        this.nombreJugador1 = nombreJugador1.trim().isEmpty() ? "Jugador 1" : nombreJugador1.trim();
        this.nombreJugador2 = nombreJugador2.trim().isEmpty() ? "Jugador 2" : nombreJugador2.trim();
        this.puntosJugador1 = 0;
        this.puntosJugador2 = 0;
        this.rondaActual = 1;
    }

    public String getNombreProponente() {
        return (rondaActual % 2 != 0) ? nombreJugador1 : nombreJugador2;
    }

    public String getNombreAdivinador() {
        return (rondaActual % 2 != 0) ? nombreJugador2 : nombreJugador1;
    }

    public void registrarResultadoRonda(boolean adivinadorGano) {
        boolean jugador2Adivina = (rondaActual % 2 != 0);
        if (adivinadorGano) {
            if (jugador2Adivina) {
                puntosJugador2++;
            } else {
                puntosJugador1++;
            }
        } else {
            if (jugador2Adivina) {
                puntosJugador1++;
            } else {
                puntosJugador2++;
            }
        }
        rondaActual++;
    }

    public boolean haTerminadoCompeticion() {
        return puntosJugador1 >= VICTORIAS_PARA_GANAR
            || puntosJugador2 >= VICTORIAS_PARA_GANAR
            || rondaActual > MAX_RONDAS;
    }

    public String getMarcador() {
        return nombreJugador1 + " " + puntosJugador1 + " - " + puntosJugador2 + " " + nombreJugador2;
    }

    public String getGanadorFinal() {
        if (puntosJugador1 > puntosJugador2) {
            return nombreJugador1;
        } else if (puntosJugador2 > puntosJugador1) {
            return nombreJugador2;
        }
        return "Empate";
    }

    public int getRondaActual() {
        return rondaActual;
    }
}
