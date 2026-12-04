package personajes;
import objetos.Arma;
import objetos.Inventario;

public abstract class Jugador extends Personaje{
    public Arma armaActual;
    public Inventario inventario;

    public Jugador(String nombre, int vidaMaxima, int nivel){
        super(nombre, vidaMaxima, nivel);
    }

    public abstract void armaCorrecta(Arma arma);

    public void seleccionarObjeto(){
        inventario.seleccionarObjeto(this);
    }    

    public void setArmaActual(Arma arma){
        this.armaActual = arma;
    }
    
}