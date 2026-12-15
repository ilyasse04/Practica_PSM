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

    public int getRondaActual() {
        return rondaActual;
    }

    public int getPuntosJugador1() {
        return puntosJugador1;
    }

    public int getPuntosJugador2() {
        return puntosJugador2;
    }

    public String getNombreJugador1() {
        return nombreJugador1;
    }

    public String getNombreJugador2() {
        return nombreJugador2;
    }
}
