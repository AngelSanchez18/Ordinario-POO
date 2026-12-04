package personajes;

public class Mago extends Jugador{
    public int nivelMagia;
    public int nivelMana;

    public Mago(String nombre, int vidaMaxima, int nivel, int capacidadMaxima, int nivelMagia, int nivelMana){
        super(nombre, vidaMaxima, nivel, capacidadMaxima);
        this.nivelMagia = nivelMagia;
        this.nivelMana = nivelMana;
    }

    @Override 
    public int ataque(){
        if(nivelMana >= 10){
            nivelMana -= 10;
            return (2*nivelMagia + nivel);
        }else{
            System.out.println("Se acabo el mana, el mago le da un ataque de ansiedad y su hechizo sale mal");
            return 0;
        }
        
    }
    
}
