package objetos;

public class Pocion extends Objeto{
    public int cantidadCurada;

    public Pocion(String nombre, int peso, int cantidadCurada){
        super(nombre, peso);
        this.cantidadCurada = cantidadCurada;
    }

    public String descripcion(){
        return ("Recupera " + cantidadCurada + " puntos de salud");
    }
    
}
