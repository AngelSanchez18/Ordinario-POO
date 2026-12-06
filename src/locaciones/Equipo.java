package locaciones;
import java.util.ArrayList;
import personajes.Jugador;

public class Equipo {
    private String nombre;
    private ArrayList<Jugador> miembros;
    private Piso pisoActual;
    private Historial historial;
    private Mazmorra mazmorra;

    public Equipo(String nombre) {
        this.nombre = nombre;
        this.miembros = new ArrayList<>();
    }

    public String getNombre() {
        return nombre;
    }

    public void agregarMiembro(Jugador jugador) {
        if(miembros.contains(jugador)){
            return;
        }
        if (estaLleno()) {
            System.out.println("El equipo ya tiene 3 miembros. No se puede agregar más.");
            return;
        }
        if (jugador == null) {
            throw new IllegalArgumentException("El jugador no puede ser nulo");
        }
        if(jugador.getEquipo() != null){
            jugador.getEquipo().retirarMiembro(jugador);
        }
        miembros.add(jugador);
        jugador.setEquipo(this);
        if(historial != null){
            jugador.setHistorial(historial);
        }
        if(pisoActual != null){
            jugador.setPisoActual(pisoActual);
        }
    }

    public void setHistorial(Historial historial){
        this.historial = java.util.Objects.requireNonNull(historial, "El historial no puede ser null");
        for(Jugador jugador : miembros){
            jugador.setHistorial(historial);
        }
    }

    public void setPisoActual(Piso piso){
        this.pisoActual = java.util.Objects.requireNonNull(piso, "El piso no puede ser null");
        for(Jugador jugador : miembros){
            jugador.setPisoActual(piso);
        }
    }

    void vincularMazmorra(Mazmorra mazmorra){
        if(this.mazmorra != null && this.mazmorra != mazmorra){
            this.mazmorra.retirarEquipo(this);
        }
        this.mazmorra = mazmorra;
    }

    void desvincularMazmorra(){
        mazmorra = null;
        pisoActual = null;
        historial = null;
        for(Jugador jugador : miembros){
            jugador.setPisoActual(null);
            jugador.setHistorial(new Historial());
        }
    }

    public void retirarMiembro(Jugador jugador){
        if(miembros.remove(jugador)){
            jugador.setEquipo(null);
            jugador.setPisoActual(null);
            jugador.setHistorial(new Historial());
        }
    }

    public void disolver(){
        if(mazmorra != null){
            mazmorra.retirarEquipo(this);
        }
        for(Jugador jugador : new ArrayList<>(miembros)){
            retirarMiembro(jugador);
        }
        pisoActual = null;
        historial = null;
    }

    public boolean estaDerrotado(){
        if(miembros.size() != 3){
            return false;
        }
        for(Jugador jugador : miembros){
            if(jugador.estaVivo()){
                return false;
            }
        }
        return true;
    }

    public void comprobarDerrota(){
        if(mazmorra != null && estaDerrotado()){
            Mazmorra actual = mazmorra;
            disolver();
            if(actual.getEquipos().isEmpty()){
                actual.eliminar();
            }
        }
    }

    public void listarMiembros() {
        if (miembros.isEmpty()) {
            System.out.println("No hay miembros en el equipo.");
        } else {
            System.out.println("Miembros del equipo " + nombre + ":");
            for (Jugador jugador : miembros) {
                System.out.println("- " + jugador.getNombre());
            }
        }
    }

    public boolean estaLleno(){
        return miembros.size() >= 3;
    }
}
