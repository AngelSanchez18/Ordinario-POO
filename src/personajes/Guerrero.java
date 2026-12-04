package personajes;
import objetos.Arma;

public class Guerrero extends Jugador{
    public int fuerza;

    public Guerrero(String nombre, int vidaMaxima, int nivel, int fuerza){
        super(nombre, vidaMaxima, nivel);
        this.fuerza = fuerza;
    }

    @Override 
    public void armaCorrecta(Arma arma){
        if(arma.getNombre().equals("Espada")){
            System.out.println("Has equipado la espada correctamente.");
        } else {
            System.out.println("El guerrero solo puede usar espadas.");
        }
    }

    @Override 
    public int ataque(){
        return fuerza + 2*nivel + (armaActual != null ? armaActual.getDanoBase() : 0);
    }


}
