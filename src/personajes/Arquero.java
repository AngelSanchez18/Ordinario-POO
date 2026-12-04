package personajes;

public class Arquero extends Jugador{
    public int nivelPunteria;
    public int cantidadFlechas;

    public Arquero(String nombre, int vidaMaxima, int nivel, int capacidadMaxima, int nivelPunteria, int cantidadFlechas){
        super(nombre, vidaMaxima, nivel, capacidadMaxima);
        this.nivelPunteria = nivelPunteria;
        this.cantidadFlechas = cantidadFlechas;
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
