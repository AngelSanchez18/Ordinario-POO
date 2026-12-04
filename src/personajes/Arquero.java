package personajes;
import objetos.Arma;

public class Arquero extends Jugador{
    public int nivelPunteria;
    public int cantidadFlechas;

    public Arquero(String nombre, int vidaMaxima, int nivel, int nivelPunteria, int cantidadFlechas){
        super(nombre, vidaMaxima, nivel);
        this.nivelPunteria = nivelPunteria;
        this.cantidadFlechas = cantidadFlechas;
    }

    @Override 
    public void armaCorrecta(Arma arma){
        if(arma.getNombre().equals("Arco")){
            System.out.println("El arquero puede usar este arma");
        }else{
            System.out.println("El arquero no puede usar este arma");
        }
    }
    
    @Override 
    public int ataque(){
        if(cantidadFlechas > 0){
            cantidadFlechas--;
            return(nivelPunteria + 2*nivel);
        }else{
            System.out.println("Se acabaron las flechas");
            return 0;
        }
    }
    
}
