package locaciones;

import java.time.LocalDateTime;

public class Evento {
    private final String jugadorAtacante;
    private final String jugadorAtacado;
    private final int danoHecho;
    private final int vidaAnterior;
    private final int vidaRestante;
    private final LocalDateTime fecha = LocalDateTime.now();

    public Evento(String jugadorAtacante, String jugadorAtacado, int danoHecho, int vidaAnterior, int vidaRestante){
        this.jugadorAtacante = jugadorAtacante;
        this.jugadorAtacado = jugadorAtacado;
        this.danoHecho = danoHecho;
        this.vidaAnterior = vidaAnterior;
        this.vidaRestante = vidaRestante;
    }

    public String getJugadorAtacante(){ return jugadorAtacante; }
    public String getJugadorAtacado(){ return jugadorAtacado; }
    public int getDanoHecho(){ return danoHecho; }
    public int getVidaAnterior(){ return vidaAnterior; }
    public int getVidaRestante(){ return vidaRestante; }
    public LocalDateTime getFecha(){ return fecha; }

    @Override
    public String toString(){
        return jugadorAtacante + " ataco a " + jugadorAtacado + " por " + danoHecho
            + " de dano (vida: " + vidaAnterior + " -> " + vidaRestante + ")";
    }
}
