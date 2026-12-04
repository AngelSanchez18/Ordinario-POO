package objetos;
import personajes.Jugador;

public class Arma extends Objeto{
    int danoBase;
    Tipo tipo;

    public Arma(String nombre, int peso, int danoBase, Tipo tipo) {
        super(nombre, peso);
        this.danoBase = danoBase;
        this.tipo = tipo;
    }

    public void usar(Jugador jugador){
        jugador.setArmaActual(this);
    }

    @Override 
    public String descripcion(){
        return ("Ataque base de " + danoBase);
    }

    public int getDanoBase(){
        return danoBase;
    }
}
