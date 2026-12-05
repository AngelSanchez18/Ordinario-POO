package locaciones;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Historial {
    private final List<String> historial;
    private boolean eliminado;
    private final List<Evento> ataques = new ArrayList<>();

    public Historial(){
        historial = new ArrayList<String>();
    }

    public List<String> getHistorial(){
        return Collections.unmodifiableList(historial);
    }

    public List<Evento> getAtaques(){
        return Collections.unmodifiableList(ataques);
    }

    public void registrarAtaque(Evento evento){
        if(eliminado){
            return;
        }
        java.util.Objects.requireNonNull(evento, "El evento no puede ser null");
        ataques.add(evento);
        agregarEvento(evento.toString());
    }

    public void eliminar(){
        historial.clear();
        ataques.clear();
        eliminado = true;
    }

    public void agregarEvento(String evento){
        if(eliminado){
            return;
        }
        if(evento == null || evento.trim().isEmpty()){
            throw new IllegalArgumentException("El evento no puede estar vacio");
        }
        historial.add(evento);
    }
    
}
