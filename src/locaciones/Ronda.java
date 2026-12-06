package locaciones;

import java.util.Objects;
import objetos.Arma;
import personajes.Enemigo;
import personajes.Jugador;

/** Un turno del jugador y, si el enemigo sobrevive, un turno de respuesta. */
public class Ronda {
    private final Jugador jugador;
    private final Enemigo enemigo;
    private final Historial historial = new Historial();
    private boolean jugada;

    public Ronda(Jugador jugador, Enemigo enemigo){
        this.jugador = Objects.requireNonNull(jugador, "Falta el jugador");
        this.enemigo = Objects.requireNonNull(enemigo, "Falta el enemigo");
    }

    public void jugar(){
        if(jugada){
            throw new IllegalStateException("Esta ronda ya se jugo");
        }
        if(!jugador.estaVivo() || !enemigo.estaVivo()){
            throw new IllegalStateException("Ambos participantes deben estar vivos");
        }
        jugada = true;
        Arma arma = jugador.getArmaActual();
        registrar(arma == null ? jugador.atacar(enemigo) : jugador.atacar(enemigo, arma));
        if(enemigo.estaVivo() && jugador.estaVivo()){
            registrar(enemigo.atacar(jugador));
        }
    }

    private void registrar(Evento ataque){
        if(ataque != null){
            historial.registrarAtaque(ataque);
        }
    }

    public Historial getHistorial(){
        return historial;
    }
}
