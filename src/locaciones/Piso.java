package locaciones;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Objects;
import objetos.Objeto;

public class Piso {
    private final List<Objeto> objetosTirados;
    
    public Piso(){
        objetosTirados = new ArrayList<Objeto>();
    }

    public List<Objeto> getObjetosTirados(){
        return Collections.unmodifiableList(objetosTirados);
    }

    public void agregarObjeto(Objeto objeto){
        objetosTirados.add(Objects.requireNonNull(objeto, "El objeto no puede ser null"));
    }

    public boolean retirarObjeto(Objeto objeto){
        return objetosTirados.remove(objeto);
    }
}
