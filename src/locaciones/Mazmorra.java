package locaciones;
import java.util.Objects;
import objetos.Objeto;

public class Mazmorra{
    private final String nombre;
    private Equipo equipo;
    private Historial historial;
    private boolean eliminada;
    private Piso piso;

    public Mazmorra(String nombre, Equipo equipo){
        if(nombre == null || nombre.trim().isEmpty()){
            throw new IllegalArgumentException("El nombre no puede estar vacio");
        }
        this.nombre = nombre;
        historial = new Historial();
        setEquipo(equipo);
        setPiso(new Piso());
    }

    public String getNombre(){
        return nombre;
    }

    public Equipo getEquipo(){
        return equipo;
    }

    public final void setEquipo(Equipo equipo){
        comprobarActiva();
        if(this.equipo == equipo){
            return;
        }
        if(this.equipo != null){
            this.equipo.desvincularMazmorra();
        }
        this.equipo = equipo;
        if(equipo != null){
            equipo.vincularMazmorra(this);
            equipo.setHistorial(historial);
            if(piso != null){
                equipo.setPisoActual(piso);
            }
        }
    }

    public Historial getHistorial(){
        return historial;
    }

    public Piso getPiso(){
        return piso;
    }

    public final void setPiso(Piso piso){
        comprobarActiva();
        this.piso = Objects.requireNonNull(piso, "El piso no puede ser null");
        if(equipo != null){
            equipo.setPisoActual(this.piso);
        }
    }

    public void agregarObjetoAlPiso(Objeto objeto){
        comprobarActiva();
        piso.agregarObjeto(objeto);
    }

    public boolean estaEliminada(){
        return eliminada;
    }

    public void eliminar(){
        if(eliminada){
            return;
        }
        if(equipo != null){
            Equipo anterior = equipo;
            setEquipo(null);
            anterior.disolver();
        }
        piso.limpiar();
        historial.eliminar();
        piso = null;
        historial = null;
        eliminada = true;
    }

    private void comprobarActiva(){
        if(eliminada){
            throw new IllegalStateException("La mazmorra fue eliminada");
        }
    }
}
