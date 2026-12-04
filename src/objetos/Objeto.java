package objetos;
import personajes.Jugador;

public abstract class Objeto {
    private final String nombre;
    private final int peso;

    public Objeto(String nombre, int peso) {
        if(nombre == null || nombre.trim().isEmpty()){
            throw new IllegalArgumentException("El nombre no puede estar vacio");
        }
        if(peso < 0){
            throw new IllegalArgumentException("El peso no puede ser negativo");
        }
        this.nombre = nombre;
        this.peso = peso;
    }

    public abstract void usar(Jugador jugador);

    public abstract String descripcion();
    
    public String getNombre(){
        return nombre;
    }

    public int getPeso(){
        return peso;
    }
}
