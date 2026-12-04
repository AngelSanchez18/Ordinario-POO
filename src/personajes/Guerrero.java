package personajes;

public class Guerrero extends Jugador{
    public int fuerza;

    public Guerrero(String nombre, int vidaMaxima, int nivel, int capacidadMaxima, int fuerza){
        super(nombre, vidaMaxima, nivel, capacidadMaxima);
        this.fuerza = fuerza;
    }

    @Override 
    public int ataque(){
        return fuerza + 2*nivel;
    }

    
}
