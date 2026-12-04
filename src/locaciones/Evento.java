package locaciones;
import personajes.Jugador;

public class Evento {
    protected Jugador atacante;
    protected Jugador atacado;
    protected int danoHecho;

    public Evento(Jugador atacante, Jugador atacado, int danoHecho){
        this.atacante = atacante;
        this.atacado = atacado;
        this.danoHecho = danoHecho;
    }
}
