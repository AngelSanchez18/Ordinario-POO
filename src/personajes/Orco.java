package personajes;

public class Orco extends Enemigo{
    private int fuerzaOrco;

    public Orco(String nombre, int vidaMaxima, int nivel, int nivelMaldad){
        super(nombre, vidaMaxima, nivel, nivelMaldad);
    }

    public int getFuerzaOrco(){
        return fuerzaOrco;
    }

    public void setFuerzaOrco(int fuerzaOrco){
        if(fuerzaOrco < 0){
            throw new IllegalArgumentException("La fuerza del orco no puede ser negativa");
        }
        this.fuerzaOrco = fuerzaOrco;
    }

    @Override
    public int ataque(){
        return(fuerzaOrco + getNivelMaldad() + getNivel());
    }
}