package objetos;
import personajes.Jugador;

public class Arma extends Objeto{
    private final int danoBase;
    private final Tipo tipo;

    public Arma(String nombre, int peso, int danoBase, Tipo tipo) {
        super(nombre, peso);
        if(danoBase < 0){
            throw new IllegalArgumentException("El dano base no puede ser negativo");
        }
        if(tipo == null){
            throw new IllegalArgumentException("El arma debe tener un tipo");
        }
        this.danoBase = danoBase;
        this.tipo = tipo;
    }

    @Override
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

    public Tipo getTipo(){
        return tipo;
    }
}
