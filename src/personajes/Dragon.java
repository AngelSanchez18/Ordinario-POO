package personajes;

public class Dragon extends Enemigo{
    private boolean lanzaFuego;

    public Dragon(String nombre, int vidaMaxima, int nivel, int nivelMaldad, boolean lanzaFuego){
        super(nombre, vidaMaxima, nivel, nivelMaldad);
        this.lanzaFuego = lanzaFuego;
    }

    public boolean isLanzaFuego(){
        return lanzaFuego;
    }

    public void setLanzaFuego(boolean lanzaFuego){
        this.lanzaFuego = lanzaFuego;
    }

    @Override
    public int ataque(){
        if(lanzaFuego){
            return (2*getNivelMaldad() + 2*getNivel() + 50);
        }
        return (2*getNivelMaldad() + 2*getNivel());
    }
}
