package personajes;

public abstract class Jugador extends Personaje{
    public int capacidadMaxima;

    public Jugador(String nombre, int vidaMaxima, int nivel, int capacidadMaxima){
        super(nombre, vidaMaxima, nivel);
        this.capacidadMaxima = capacidadMaxima;
    }

    public void seleccionarObjeto(){

    }

    
}