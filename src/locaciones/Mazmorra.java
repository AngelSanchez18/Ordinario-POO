package locaciones;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Objects;
import objetos.Objeto;
import personajes.Enemigo;

public class Mazmorra{
    private final String nombre;
    private final ArrayList<Equipo> equipos = new ArrayList<>();
    private final ArenaEnemigos arena = new ArenaEnemigos();
    private Historial historial;
    private boolean eliminada;
    private Piso piso;

    public Mazmorra(String nombre){
        if(nombre == null || nombre.trim().isEmpty()){
            throw new IllegalArgumentException("El nombre no puede estar vacio");
        }
        this.nombre = nombre;
        historial = new Historial();
        piso = new Piso();
    }

    public Mazmorra(String nombre, Equipo equipo){
        this(nombre);
        if(equipo != null){
            agregarEquipo(equipo);
        }
    }

    public String getNombre(){
        return nombre;
    }

    public List<Equipo> getEquipos(){
        return Collections.unmodifiableList(equipos);
    }

    public final void agregarEquipo(Equipo equipo){
        comprobarActiva();
        Objects.requireNonNull(equipo, "El equipo no puede ser null");
        if(!equipos.contains(equipo)){
            equipo.vincularMazmorra(this);
            equipos.add(equipo);
            equipo.setHistorial(historial);
            equipo.setPisoActual(piso);
        }
    }

    public final void retirarEquipo(Equipo equipo){
        comprobarActiva();
        if(equipos.remove(equipo)){
            equipo.desvincularMazmorra();
        }
    }

    // Compatibilidad con partidas de un solo equipo.
    public Equipo getEquipo(){
        return equipos.isEmpty() ? null : equipos.get(0);
    }

    /** Deja solo el equipo indicado, o ninguno si es null. */
    public final void setEquipo(Equipo equipo){
        comprobarActiva();
        for(Equipo actual : new ArrayList<>(equipos)){
            if(actual != equipo){
                retirarEquipo(actual);
            }
        }
        if(equipo != null){
            agregarEquipo(equipo);
        }
    }

    public void agregarEnemigo(Enemigo enemigo){
        comprobarActiva();
        arena.agregarEnemigo(enemigo);
        enemigo.setHistorial(historial);
    }

    public List<Enemigo> getEnemigos(){
        return arena.getEnemigos();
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
        for(Equipo equipo : equipos){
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
        for(Equipo equipo : new ArrayList<>(equipos)){
            equipo.disolver();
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
