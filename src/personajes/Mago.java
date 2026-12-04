package personajes;
import objetos.Arma;
import objetos.Tipo;

public class Mago extends Jugador{
    private int nivelMagia;
    private int nivelMana;

    public Mago(String nombre, int vidaMaxima, int nivel, int nivelMagia, int nivelMana){
        super(nombre, vidaMaxima, nivel);
        setNivelMagia(nivelMagia);
        setNivelMana(nivelMana);
    }

    @Override 
    public boolean armaCorrecta(Arma arma){
        if(arma != null && arma.getTipo() == Tipo.VARA){
            System.out.println("Has equipado la vara correctamente.");
            return true;
        } else {
            System.out.println("El mago solo puede usar varas.");
            return false;
        }
    }

    public int getNivelMagia(){
        return nivelMagia;
    }

    public final void setNivelMagia(int nivelMagia){
        if(nivelMagia < 0){
            throw new IllegalArgumentException("El nivel de magia no puede ser negativo");
        }
        this.nivelMagia = nivelMagia;
    }

    public int getNivelMana(){
        return nivelMana;
    }

    public final void setNivelMana(int nivelMana){
        if(nivelMana < 0){
            throw new IllegalArgumentException("El mana no puede ser negativo");
        }
        this.nivelMana = nivelMana;
    }

    @Override 
    public int ataque(){
        if(nivelMana >= 10){
            nivelMana -= 10;
            return (2*nivelMagia + getNivel());
        }else{
            System.out.println("Se acabo el mana, el mago le da un ataque de ansiedad y su hechizo sale mal");
            return 0;
        }
        
    }
    
}
