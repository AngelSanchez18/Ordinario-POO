package personajes;
import objetos.Arma;
import objetos.Tipo;

public class Arquero extends Jugador{
    private int nivelPunteria;
    private int cantidadFlechas;

    public Arquero(String nombre, int vidaMaxima, int nivel, int nivelPunteria, int cantidadFlechas){
        super(nombre, vidaMaxima, nivel);
        setNivelPunteria(nivelPunteria);
        setCantidadFlechas(cantidadFlechas);
    }

    @Override 
    public boolean armaCorrecta(Arma arma){
        if(arma != null && arma.getTipo() == Tipo.ARCO){
            System.out.println("Arco equipado correctamente");
            return true;
        }else{
            System.out.println("El arquero no puede usar este arma");
            return false;
        }
    }

    public int getNivelPunteria(){
        return nivelPunteria;
    }

    public final void setNivelPunteria(int nivelPunteria){
        if(nivelPunteria < 0){
            throw new IllegalArgumentException("La punteria no puede ser negativa");
        }
        this.nivelPunteria = nivelPunteria;
    }

    public int getCantidadFlechas(){
        return cantidadFlechas;
    }

    public final void setCantidadFlechas(int cantidadFlechas){
        if(cantidadFlechas < 0){
            throw new IllegalArgumentException("La cantidad de flechas no puede ser negativa");
        }
        this.cantidadFlechas = cantidadFlechas;
    }
    
    @Override 
    public int ataque(){
        if(cantidadFlechas > 0){
            cantidadFlechas--;
            return(nivelPunteria + 2*getNivel());
        }else{
            System.out.println("Se acabaron las flechas");
            return 0;
        }
    }
    
}
