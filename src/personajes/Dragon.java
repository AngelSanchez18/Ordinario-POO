package personajes;

public class Dragon extends Enemigo{
    public boolean lanzaFuego;

    public Dragon(String nombre, int vidaMaxima, int nivel, int nivelMaldad, boolean lanzaFuego){
        super(nombre, vidaMaxima, nivel, nivelMaldad);
        this.lanzaFuego = lanzaFuego;
    }

    public int ataque(){
        if(lanzaFuego){
            return (2*nivelMaldad + 2*nivel + 50);
        }
        return (2*nivelMaldad + 2*nivel);
    }
}
