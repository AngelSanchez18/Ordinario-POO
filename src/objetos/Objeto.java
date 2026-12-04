package objetos;
import personajes.Jugador;

public abstract class Objeto {
    public String nombre;
    public int peso;

    public Objeto(String nombre, int peso) {
        this.nombre = nombre;
        this.peso = peso;
    }

    public abstract void usar(Jugador jugador);

    public abstract String descripcion();
    
    public String getNombre(){
        return nombre;
    }
}
