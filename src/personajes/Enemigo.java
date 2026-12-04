package personajes;

public abstract class Enemigo extends Personaje{
    public int nivelMaldad;
    
    public Enemigo(String nombre, int vidaMaxima, int nivel, int nivelMaldad){
        super(nombre, vidaMaxima, nivel);
        this.nivelMaldad = nivelMaldad;
    }

    public void reirseJugador(){

    }

    public void curarse(){

    }
}