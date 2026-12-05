package personajes;
import locaciones.Piso;
import objetos.Objeto;
import objetos.Arma;
import objetos.Inventario;

public abstract class Jugador extends Personaje{
    private Arma armaActual;
    private final Inventario inventario;
    private Piso pisoActual;

    public Jugador(String nombre, int vidaMaxima, int nivel){
        super(nombre, vidaMaxima, nivel);
        inventario = new Inventario(nivel);
    }

    public abstract boolean armaCorrecta(Arma arma);

    public void seleccionarObjeto(){
        inventario.seleccionarObjeto(this);
    }    

    public void recibirAtaque(int ataque){
        if(!estaVivo()){
            System.out.println("Dejalo, ya esta muerto");
            return;
        }

        if(ataque < 0){
            System.out.println("No puedes atacar con un valor negativo");
            return;
        }

        vidaActual = vidaActual - ataque;
        if(vidaActual <= 0){
            System.out.println(nombre + " ha sido exterminado.");
            vidaActual = 0;
            morir();
        }
    }    

    public Arma getArmaActual(){
        return armaActual;
    }

    public Inventario getInventario(){
        return inventario;
    }

    public Piso getPisoActual(){
        return pisoActual;
    }

    public void setPisoActual(Piso piso){
        this.pisoActual = java.util.Objects.requireNonNull(piso, "El piso no puede ser null");
    }

    public final void setArmaActual(Arma arma){
        // null permite desequipar el arma.
        if(arma == null || armaCorrecta(arma)){
            this.armaActual = arma;
        }
    }

    public int getVidaActual(){
        return vidaActual;
    }

    public int getVidaMaxima(){
        return vidaMaxima;
    }

    public void morir(){
        vidaActual = 0;
        if(pisoActual != null){
            for(Objeto objeto : inventario.getInventario()){
                pisoActual.agregarObjeto(objeto);
            }
            inventario.limpiarInventario();
        }
        // Sin un piso asignado se conservan los objetos para no perderlos.
        setArmaActual(null);
    }
}