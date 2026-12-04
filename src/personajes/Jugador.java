package personajes;
import objetos.Arma;
import objetos.Inventario;

public abstract class Jugador extends Personaje{
    public int capacidadMaxima;
    public Arma armaActual;
    public Inventario inventario;

    public Jugador(String nombre, int vidaMaxima, int nivel, int capacidadMaxima){
        super(nombre, vidaMaxima, nivel);
        this.capacidadMaxima = capacidadMaxima;
    }

    public void seleccionarObjeto(){

    }

    
}