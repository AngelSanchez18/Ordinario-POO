package locaciones;

public class Evento {
    protected String jugadorAtacante;
    protected String jugadorAtacado;
    protected int danoHecho;

    public Evento(String jugadorAtacante, String jugadorAtacado, int danoHecho){
        this.jugadorAtacante = jugadorAtacante;
        this.jugadorAtacado = jugadorAtacado;
        this.danoHecho = danoHecho;
    }
}
