package personajes;

public abstract class Personaje{
    public String nombre;
    public int vidaMaxima;
    public int vidaActual;
    public int nivel;
    public boolean estaVivo;

    public Personaje(String nombre, int vidaMaxima, int nivel){
        this.nombre = nombre;
        this.vidaMaxima = vidaMaxima;
        this.vidaActual = vidaMaxima;
        this.nivel = nivel;
        estaVivo = true;
    }

    public abstract int ataque();
    
    public void recibirAtaque(int ataque){
        vidaActual = vidaActual - ataque;
        if(vidaActual <= 0){
            System.out.println(nombre + " ha sido exterminado.");
            estaVivo = false;
            vidaActual = 0;
        }
    }
}