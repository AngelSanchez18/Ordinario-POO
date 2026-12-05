package locaciones;
import java.util.ArrayList;
import personajes.Jugador;

public class Equipo {
    private String nombre;
    private ArrayList<Jugador> miembros;
    private Piso pisoActual;

    public Equipo(String nombre) {
        this.nombre = nombre;
        this.miembros = new ArrayList<>();
    }

    public String getNombre() {
        return nombre;
    }

    public void agregarMiembro(Jugador jugador) {
        if (estaLleno()) {
            System.out.println("El equipo ya tiene 3 miembros. No se puede agregar más.");
            return;
        }
        if (jugador == null) {
            throw new IllegalArgumentException("El jugador no puede ser nulo");
        }
        miembros.add(jugador);
        if(pisoActual != null){
            jugador.setPisoActual(pisoActual);
        }
    }

    public void setPisoActual(Piso piso){
        this.pisoActual = java.util.Objects.requireNonNull(piso, "El piso no puede ser null");
        for(Jugador jugador : miembros){
            jugador.setPisoActual(piso);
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
