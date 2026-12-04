package personajes;

public abstract class Enemigo extends Personaje{
    private int nivelMaldad;
    
    public Enemigo(String nombre, int vidaMaxima, int nivel, int nivelMaldad){
        super(nombre, vidaMaxima, nivel);
        setNivelMaldad(nivelMaldad);
    }

    public int getNivelMaldad(){
        return nivelMaldad;
    }

    public final void setNivelMaldad(int nivelMaldad){
        if(nivelMaldad < 0){
            throw new IllegalArgumentException("El nivel de maldad no puede ser negativo");
        }
        this.nivelMaldad = nivelMaldad;
    }

    public void reirseJugador(){
        System.out.println(nombre + " se rie de ti, eres un debil");
    }

    public void morir(){
        vidaActual = 0;
        System.out.println(nombre + " ha sido exterminado.");
    }
}