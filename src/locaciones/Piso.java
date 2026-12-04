package locaciones;
import java.util.ArrayList;
import java.util.List;
import objetos.Objeto;

public class Piso {
    private final List<Objeto> objetosTirados;
    
    public Piso(){
        objetosTirados = new ArrayList<Objeto>();
    }

    public void agregarObjeto(Objeto objeto){
        if(objeto == null){
            throw new IllegalArgumentException("El objeto no puede ser nulo");
        }
        objetosTirados.add(objeto);
    }
}
