package objetos;
import personajes.Jugador;

public class Pocion extends Objeto{
    public int cantidadCurada;

    public Pocion(String nombre, int peso, int cantidadCurada){
        super(nombre, peso);
        this.cantidadCurada = cantidadCurada;
    }

    @Override
    public void usar(Jugador jugador){
        jugador.vidaActual += cantidadCurada;
        if(jugador.vidaActual > jugador.vidaMaxima){
            jugador.vidaActual = jugador.vidaMaxima;
        }
    }

    public String descripcion(){
        return ("Recupera " + cantidadCurada + " puntos de salud");
    }
    
}
