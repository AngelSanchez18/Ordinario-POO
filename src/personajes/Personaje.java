package personajes;

public abstract class Personaje{
    public String nombre;
    public int vidaMaxima;
    public int vidaActual;
    public int nivel;

    public Personaje(String nombre, int vidaMaxima, int nivel){
        this.nombre = nombre;
        this.vidaMaxima = vidaMaxima;
        this.vidaActual = vidaMaxima;
        this.nivel = nivel;
    }

    public abstract int ataque();
    
    public void recibirAtaque(int ataque){
        if(!estaVivo()){
            System.out.println("Dejalo, ya esta muerto");
            return;
        }

        if(ataque < 0){
            System.out.println("No puedes atacar con un valor negativo");
            return;
        }

        vidaActual = vidaActual - ataque;
        if(vidaActual <= 0){
            System.out.println(nombre + " ha sido exterminado.");
            vidaActual = 0;
        }
    }

    public abstract void morir();

    public boolean estaVivo(){
        return vidaActual > 0;
    }

    public int getNivel(){
        return nivel;
    }

    public String getNombre(){
        return nombre;
    }
}