package personajes;
import objetos.Arma;
import objetos.Tipo;

public class Guerrero extends Jugador{
    private int fuerza;

    public Guerrero(String nombre, int vidaMaxima, int nivel, int fuerza){
        super(nombre, vidaMaxima, nivel);
        setFuerza(fuerza);
    }

    @Override 
    public boolean armaCorrecta(Arma arma){
        if(arma != null && arma.getTipo() == Tipo.ESPADA){
            System.out.println("Has equipado la espada correctamente.");
            return true;
        } else {
            System.out.println("El guerrero solo puede usar espadas.");
            return false;
        }
    }

    @Override 
    public int ataque(){
        Arma arma = getArmaActual();
        return fuerza + 2*getNivel() + (arma != null ? arma.getDanoBase() : 0);
    }

    public int getFuerza(){
        return fuerza;
    }

    public final void setFuerza(int fuerza){
        if(fuerza < 0){
            throw new IllegalArgumentException("La fuerza no puede ser negativa");
        }
        this.fuerza = fuerza;
    }
}
