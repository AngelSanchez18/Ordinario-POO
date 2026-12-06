package objetos;
import personajes.Jugador;

public class Pocion extends Objeto{
    private final int cantidadCurada;

    public Pocion(String nombre, int peso, int cantidadCurada){
        super(nombre, peso);
        if(cantidadCurada < 0){
            throw new IllegalArgumentException("La cantidad curada no puede ser negativa");
        }
        this.cantidadCurada = cantidadCurada;
    }

    @Override
    public void usar(Jugador jugador){
        if(jugador.getVidaActual() == jugador.getVidaMaxima()){
            System.out.println("No puedes usar la poción, tu vida está al máximo.");
            return;
        }

        if(!jugador.estaVivo()){
            System.out.println("Los muertos no pueden usar pociones");
            return;
        }

        if(!jugador.getInventario().eliminarObjeto(this)){
            System.out.println("La poción no está en tu inventario.");
            return;
        }
        jugador.vidaActual += Math.min(cantidadCurada, jugador.getVidaMaxima() - jugador.getVidaActual());
    }

    public int getCantidadCurada(){
        return cantidadCurada;
    }

    @Override
    public String descripcion(){
        return ("Recupera " + cantidadCurada + " puntos de salud");
    }
    
}
