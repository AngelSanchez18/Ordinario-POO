package locaciones;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Historial {
    private final List<String> historial;

    public Historial(){
        historial = new ArrayList<String>();
    }

    public List<String> getHistorial(){
        return Collections.unmodifiableList(historial);
    }

    public void agregarEvento(String evento){
        if(evento == null || evento.trim().isEmpty()){
            throw new IllegalArgumentException("El evento no puede estar vacio");
        }
        historial.add(evento);
    }
    
}
