package personajes;

public class Orco extends Enemigo{
    public int fuerzaOrco;

    public Orco(String nombre, int vidaMaxima, int nivel, int nivelMaldad){
        super(nombre, vidaMaxima, nivel, nivelMaldad);
    }

    public int ataque(){
        return(fuerzaOrco + nivelMaldad + nivel);
    }
}