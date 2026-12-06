package personajes;
import locaciones.Piso;
import locaciones.Equipo;
import locaciones.Evento;
import objetos.Objeto;
import objetos.Arma;
import objetos.Inventario;

public abstract class Jugador extends Personaje{
    private Arma armaActual;
    private Inventario inventario;
    private Piso pisoActual;
    private Equipo equipo;

    public Jugador(String nombre, int vidaMaxima, int nivel){
        super(nombre, vidaMaxima, nivel);
        inventario = new Inventario(nivel);
    }

    public abstract boolean armaCorrecta(Arma arma);

    public Evento atacar(Personaje objetivo, Arma armaActual){
        if(armaActual == null){
            throw new IllegalArgumentException("El arma no puede ser nula");
        }
        return realizarAtaque(objetivo, armaActual.getDanoBase());
    }

    public void seleccionarObjeto(){
        if(inventario != null){
            inventario.seleccionarObjeto(this);
        }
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
        this.pisoActual = piso;
    }

    public Equipo getEquipo(){
        return equipo;
    }

    public void setEquipo(Equipo equipo){
        this.equipo = equipo;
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
        if(inventario == null){
            return;
        }
        if(pisoActual != null){
            for(Objeto objeto : inventario.getInventario()){
                pisoActual.agregarObjeto(objeto);
            }
        }
        inventario.limpiarInventario();
        inventario = null;
        setArmaActual(null);
        if(equipo != null){
            equipo.comprobarDerrota();
        }
    }
}